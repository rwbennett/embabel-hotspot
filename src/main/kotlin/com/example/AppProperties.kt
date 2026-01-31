
package com.example

import com.example.property.AuthenticationProperties
import com.example.property.PropertyMapper
import org.springframework.aot.hint.annotation.RegisterReflectionForBinding
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.NestedConfigurationProperty

@RegisterReflectionForBinding
data class BedrockProperties(
    /*
    The AWS region to configure the Bedrock client for.
    The Bedrock client does not seem to honor the spring.ai.bedrock.aws.region property,
    so we set it in AwsConfig ourselves when configuring the client.
     */
    val region: String = "",
    val guardRailsEnabled: Boolean = false,
    val guardrailId: String = "",
    /*
    This is the version of the guardrail to use. In the AWS console, this is displayed in the name field,
    e.g. "Version 5". It is referred to via the API just by the integer part of the name, however, e.g. "5".
     */
    val guardrailVersion: String = "",
) : PropertyMapper

@ConfigurationProperties("app")
@RegisterReflectionForBinding
data class AppProperties(
    @NestedConfigurationProperty val authentication: AuthenticationProperties = AuthenticationProperties(),
    @NestedConfigurationProperty val bedrock: BedrockProperties = BedrockProperties(),
) : PropertyMapper
