
package com.example.goal

import com.embabel.agent.api.annotation.AchievesGoal
import com.embabel.agent.api.annotation.Action
import com.embabel.agent.api.annotation.Agent
import com.example.model.VERSION_1
import com.example.model.Response1
import com.example.model.Link1
import mu.KotlinLogging

private val LOGGER = KotlinLogging.logger {}

@Agent(description = "Handle category C queries")
class Component3 {
    @Action
    @AchievesGoal(
        description = """
        This goal should never be selected
    """,
    )
    @Suppress("Unused")
    fun action24(): Response1 {
        LOGGER.info { "action24 invoked" }
        return Response1(
            version = VERSION_1,
            text = "This query type is not currently supported.",
            links = listOf(
                Link1(
                    a = "https://example.com/docs",
                    b = "Documentation"
                )
            ),
            suggestions = emptyList(),
            visual = null,
        )
    }
}
