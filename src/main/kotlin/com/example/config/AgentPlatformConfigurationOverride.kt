package com.example.config

import com.embabel.agent.spi.LlmOperations
import com.embabel.agent.spi.Ranker
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary

@Configuration
class AgentPlatformConfigurationOverride {
    @Primary
    @Bean
    fun rankerOverride(
        llmOperations: LlmOperations,
        rankingProperties: RankingProperties,
    ): Ranker =
        LlmRanker(
            llmOperations = llmOperations,
            rankingProperties = rankingProperties,
        )
}
