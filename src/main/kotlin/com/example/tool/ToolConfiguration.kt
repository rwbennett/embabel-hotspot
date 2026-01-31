package com.example.tool

import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.ai.tool.method.MethodToolCallbackProvider
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ToolConfiguration {
    @Bean
    fun tools(exampleTool: ExampleTool): ToolCallbackProvider =
        MethodToolCallbackProvider
            .builder()
            .toolObjects(exampleTool)
            .build()
}
