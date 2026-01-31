package com.example.config

import com.embabel.agent.config.models.bedrock.BedrockModelDefinitions
import com.embabel.agent.config.models.bedrock.BedrockOptionsConverter
import com.embabel.agent.config.models.bedrock.EmbabelBedrockProxyChatModelBuilder
import com.embabel.agent.spi.support.springai.SpringAiLlmService
import com.embabel.common.ai.autoconfig.AbstractYamlModelLoader
import io.micrometer.observation.ObservationRegistry
import org.springframework.ai.bedrock.converse.BedrockChatOptions
import org.springframework.ai.bedrock.converse.BedrockProxyChatModel
import org.springframework.ai.chat.observation.ChatModelObservationConvention
import org.springframework.ai.model.bedrock.autoconfigure.BedrockAwsConnectionProperties
import org.springframework.beans.factory.ObjectProvider
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.core.io.DefaultResourceLoader
import org.springframework.core.io.ResourceLoader
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
import software.amazon.awssdk.regions.providers.AwsRegionProvider
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeAsyncClient
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient

class CustomBedrockModelLoader(
    resourceLoader: ResourceLoader = DefaultResourceLoader(),
    configPath: String = DEFAULT_CONFIG_PATH,
) : AbstractYamlModelLoader<BedrockModelDefinitions>(resourceLoader, configPath) {
    override fun getProviderClass() = BedrockModelDefinitions::class

    override fun createEmptyProvider() = BedrockModelDefinitions()

    override fun getProviderName() = "Bedrock"

    override fun validateModels(provider: BedrockModelDefinitions) { }

    companion object {
        /**
         * Default path to the Bedrock models YAML configuration file.
         */
        private const val DEFAULT_CONFIG_PATH = "classpath:models/bedrock-models.yml"
    }
}

@Configuration
@Primary
class CustomBedrockModels(
    private val credentialsProvider: AwsCredentialsProvider,
    private val regionProvider: AwsRegionProvider,
    private val connectionProperties: BedrockAwsConnectionProperties,
    private val observationRegistry: ObjectProvider<ObservationRegistry>,
    private val observationConvention: ObjectProvider<ChatModelObservationConvention>,
    private val bedrockRuntimeClient: ObjectProvider<BedrockRuntimeClient>,
    private val bedrockRuntimeAsyncClient: ObjectProvider<BedrockRuntimeAsyncClient>,
) {
    private val bedrockModelMetadata = CustomBedrockModelLoader().loadAutoConfigMetadata()

    @Bean("bedrockModel-$LLAMA_3_3_MODEL_NAME")
    fun llama33Model(): SpringAiLlmService = llmOf(LLAMA_3_3_MODEL_NAME)

    @Bean("bedrockModel-$GPT_OSS_20B_MODEL_NAME")
    fun gptOss20BModel(): SpringAiLlmService = llmOf(GPT_OSS_20B_MODEL_NAME)

    @Bean("bedrockModel-$GPT_OSS_120B_MODEL_NAME")
    fun gptOss120BModel(): SpringAiLlmService = llmOf(GPT_OSS_120B_MODEL_NAME)

    private fun llmOf(model: String): SpringAiLlmService {
        val constructor = EmbabelBedrockProxyChatModelBuilder::class.java.getDeclaredConstructor()
        constructor.isAccessible = true
        val builder = constructor.newInstance() as EmbabelBedrockProxyChatModelBuilder
        val modelMetadata =
            bedrockModelMetadata.models.find { it.name == model }
                ?: throw IllegalArgumentException("No bedrock model metadata for model $model")
        return SpringAiLlmService(
            name = modelMetadata.name,
            chatModel =
                builder
                    .credentialsProvider(credentialsProvider)
                    .region(regionProvider.region)
                    .timeout(connectionProperties.timeout)
                    .defaultOptions(BedrockChatOptions.builder().model(model).build())
                    .observationRegistry(observationRegistry.getIfUnique { ObservationRegistry.NOOP })
                    .bedrockRuntimeClient(bedrockRuntimeClient.getIfAvailable())
                    .bedrockRuntimeAsyncClient(bedrockRuntimeAsyncClient.getIfAvailable())
                    .build()
                    .apply<BedrockProxyChatModel> {
                        observationConvention.ifAvailable(::setObservationConvention)
                    },
            optionsConverter = BedrockOptionsConverter,
            provider = PROVIDER,
            knowledgeCutoffDate = modelMetadata.knowledgeCutoffDate,
            pricingModel = modelMetadata.pricingModel,
        )
    }

    companion object {
        const val PROVIDER = "Bedrock"
    }
}
