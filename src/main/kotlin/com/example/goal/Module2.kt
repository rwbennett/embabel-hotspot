
package com.example.goal

import com.embabel.agent.api.annotation.AchievesGoal
import com.embabel.agent.api.annotation.Action
import com.embabel.agent.api.annotation.Agent
import com.embabel.agent.api.annotation.Condition
import com.embabel.agent.api.common.OperationContext
import com.embabel.agent.domain.io.UserInput
import com.example.model.Context2
import com.example.model.Field1
import com.example.model.Spec1
import com.example.model.SpecList2
import com.example.model.Mode1
import com.example.model.Field2
import com.example.model.Suggestions2
import com.example.model.Item1
import com.example.model.FieldList2
import com.example.model.Response1
import com.example.model.Sort1
import com.example.model.SortList2
import com.example.model.Interval2
import com.example.model.Results2
import com.example.model.Link1
import com.example.model.LinkList1
import com.example.model.Set1
import com.example.model.Region1
import com.example.model.Summary2
import mu.KotlinLogging
import java.util.Date

private val LOGGER = KotlinLogging.logger { }


const val VERSION_1 = "1.0"

@Agent(description = "Process type B data")
class Component2 {
    @Condition(name = "condition2")
    fun condition2(input1: Context2): Boolean = input1.items.isEmpty()

    @Action
    @Suppress("Unused")
    fun action13(
        userInput: UserInput,
        operationContext: OperationContext,
    ): Interval2 {
        LOGGER.info { "action13 invoked" }
        return Interval2(
            a = Date(),
            b = Date(),
        )
    }

    @Action
    @Suppress("Unused")
    fun action14(
        userInput: UserInput,
        operationContext: OperationContext,
    ): Context2 {
        LOGGER.info { "action14 invoked" }
        return Context2(listOf(Region1.R1))
    }

    @Action
    @Suppress("Unused")
    fun action15(
        userInput: UserInput,
        operationContext: OperationContext,
    ): SpecList2 {
        LOGGER.info { "action15 invoked" }
        return SpecList2(
            listOf(
                Spec1(a = Field1.OPTION_A, b = Mode1.MODE_A)
            )
        )
    }

    @Action
    @Suppress("Unused")
    fun action16(
        userInput: UserInput,
        input1: Context2,
        input2: SpecList2,
        input3: FieldList2,
        input4: SortList2,
        input5: Interval2,
    ): Results2? {
        LOGGER.info { "action16 invoked" }
        return Results2(
            data = mapOf(
                Region1.R1 to Set1(
                    items = listOf(
                        mapOf("OPTION_A" to "500.0", "total_count" to "1")
                    )
                )
            )
        )
    }

    @Action
    @Suppress("Unused")
    fun action17(
        userInput: UserInput,
        operationContext: OperationContext,
    ): FieldList2 {
        LOGGER.info { "action17 invoked" }
        return FieldList2(listOf(Field2.CAT_B))
    }

    @Action
    @Suppress("Unused")
    fun action18(
        userInput: UserInput,
        operationContext: OperationContext,
    ): SortList2 {
        LOGGER.info { "action18 invoked" }
        return SortList2(
            listOf(
                Sort1(
                    a = Spec1(a = Field1.OPTION_A, b = Mode1.MODE_A),
                    b = false
                )
            )
        )
    }

    @Action(pre = ["condition2"])
    @Suppress("Unused")
    fun action19(
        operationContext: OperationContext,
        userInput: UserInput,
    ): Summary2 {
        LOGGER.info { "action19 invoked" }
        return Summary2("No data available for this workspace.")
    }

    @Action
    @Suppress("Unused")
    fun action20(
        input1: Results2,
        userInput: UserInput,
        input2: Context2,
        input3: SpecList2,
        input4: FieldList2,
        input5: Interval2,
        operationContext: OperationContext,
    ): Summary2 {
        LOGGER.info { "action20 invoked" }
        return Summary2("Sample summary of type B data.")
    }

    @Action
    @Suppress("Unused")
    fun action21(
        userInput: UserInput,
        operationContext: OperationContext,
    ): Suggestions2 {
        LOGGER.info { "action21 invoked" }
        return Suggestions2(
            listOf(
                Item1(a = "a?"),
                Item1(a = "b?")
            )
        )
    }

    @Action
    @Suppress("Unused")
    fun action22(
        userInput: UserInput,
        operationContext: OperationContext,
    ): LinkList1 {
        LOGGER.info { "action22 invoked" }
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
        Process and summarize type B metrics data.
        
        This component processes external data across providers.
        It supports grouping and filtering by provider, name, and region.
        
        This handler should be selected when the query explicitly mentions:
        - External providers
        - Provider-specific resources
    """,
    )
    @Suppress("Unused")
    fun action23(
        input1: Summary2,
        input2: LinkList1,
        input3: Suggestions2,
    ): Response1 {
        LOGGER.info { "action23 invoked" }
        return Response1(
            version = VERSION_1,
            text = input1.content,
            links = input2.items,
            suggestions = input3.items,
            visual = null,
        )
    }
}
