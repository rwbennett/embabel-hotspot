package com.example.config

import com.example.AppProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient
import software.amazon.awssdk.services.bedrockruntime.model.ConverseRequest
import software.amazon.awssdk.services.bedrockruntime.model.ConverseResponse
import software.amazon.awssdk.services.bedrockruntime.model.GuardrailConfiguration
import software.amazon.awssdk.services.bedrockruntime.model.PerformanceConfigLatency

@Configuration
class AwsConfig(
    val appProperties: AppProperties,
) {
    @Bean
    fun bedrockRuntimeClient(): BedrockRuntimeClient {
        val bedrockRuntimeClient =
            BedrockRuntimeClient
                .builder()
                .region(Region.of(appProperties.bedrock.region))
                .build()
        return GuardrailBedrockClient(
            bedrockRuntimeClient,
            appProperties.bedrock.guardRailsEnabled,
            appProperties.bedrock.guardrailId,
            appProperties.bedrock.guardrailVersion,
        )
    }
}

internal class GuardrailBedrockClient(
    private val instance: BedrockRuntimeClient,
    private val guardrailEnabled: Boolean,
    private val guardrailId: String?,
    private val guardrailVersion: String?,
) : BedrockRuntimeClient {
    override fun close() {
        instance.close()
    }

    override fun serviceName(): String? = instance.serviceName()

    override fun converse(converseRequest: ConverseRequest): ConverseResponse? {
        val newRequest =
            converseRequest
                .toBuilder()
                .apply {
                    if (guardrailEnabled) {
                        guardrailConfig(
                            GuardrailConfiguration
                                .builder()
                                .guardrailIdentifier(guardrailId)
                                .guardrailVersion(guardrailVersion)
                                .build(),
                        )
                    }
                    if (LATENCY_OPTIMIZED_SUPPORTED.contains(converseRequest.modelId())) {
                        performanceConfig { it.latency(PerformanceConfigLatency.OPTIMIZED) }
                    }
                }.build()

        // When using GPT-OSS, the response contains 2 contents,
        // first of which is null while 2nd contains actual info.
        // This throws off the ChatResponse parsing down the line so we need to filter it out
        // The first/invalid response looks like:
        //    ContentBlock(ReasoningContent=*** Sensitive Data Redacted ***)

        val response = instance.converse(newRequest)
        return response
            ?.toBuilder()
            ?.output { outputBuilder ->
                outputBuilder.message { messageBuilder ->
                    val filteredContent =
                        response
                            .output()
                            ?.message()
                            ?.content()
                            ?.filter { it.text() != null }
                            ?: emptyList()
                    messageBuilder.content(filteredContent)
                }
            }?.build()
    }
}
