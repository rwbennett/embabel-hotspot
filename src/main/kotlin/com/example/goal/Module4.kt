
package com.example.goal

import com.embabel.agent.api.annotation.AchievesGoal
import com.embabel.agent.api.annotation.Action
import com.embabel.agent.api.annotation.Agent
import com.embabel.agent.api.common.OperationContext
import com.embabel.agent.domain.io.UserInput
import com.example.model.VERSION_1
import com.example.model.Response1
import com.example.model.Link1
import com.example.model.LinkList1
import mu.KotlinLogging

private val LOGGER = KotlinLogging.logger {}

@Agent(description = "Handle category D queries")
class Component4 {
    @Action
    @Suppress("Unused")
    fun action25(
        userInput: UserInput,
        operationContext: OperationContext,
    ): LinkList1 {
        LOGGER.info { "action25 invoked" }
        return LinkList1(
            listOf(
                Link1(
                    a = "https://example.com/docs",
                    b = "Documentation"
                )
            )
        )
    }

    @Action
    @AchievesGoal(
        description = """
        This component processes specific category D queries.
        It handles requests that require special handling.
    """,
    )
    @Suppress("Unused")
    fun action26(input1: LinkList1): Response1 {
        LOGGER.info { "action26 invoked" }
        return Response1(
            version = VERSION_1,
            text = "This query type requires special handling.",
            links = input1.items,
            suggestions = emptyList(),
            visual = null,
        )
    }
}
