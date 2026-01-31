
package com.example.goal

import com.embabel.agent.api.annotation.AchievesGoal
import com.embabel.agent.api.annotation.Action
import com.embabel.agent.api.annotation.Agent
import com.embabel.agent.api.annotation.Condition
import com.embabel.agent.api.common.OperationContext
import com.embabel.agent.domain.io.UserInput
import com.example.model.Context1
import com.example.model.Field1
import com.example.model.Spec1
import com.example.model.SpecList1
import com.example.model.Mode1
import com.example.model.Type1
import com.example.model.List1A
import com.example.model.Item1
import com.example.model.Group1
import com.example.model.GroupList1
import com.example.model.VERSION_1
import com.example.model.Response1
import com.example.model.Sort1
import com.example.model.SortList1
import com.example.model.Interval1
import com.example.model.Results1
import com.example.model.Link1
import com.example.model.LinkList1
import com.example.model.Set1
import com.example.model.Region1
import com.example.model.Summary1
import mu.KotlinLogging
import java.util.Date

private val LOGGER = KotlinLogging.logger { }

@Agent(description = "Process type A data")
class Component1 {
    @Condition(name = "condition1")
    fun condition1(input1: Context1): Boolean = input1.items.isEmpty()

    @Action
    @Suppress("Unused")
    fun action1(
        userInput: UserInput,
        operationContext: OperationContext,
    ): Interval1 {
        LOGGER.info { "action1 invoked" }
        return Interval1(
            a = Date(),
            b = Date(),
        )
    }

    @Action
    @Suppress("Unused")
    fun action2(
        userInput: UserInput,
        operationContext: OperationContext,
    ): Context1 {
        LOGGER.info { "action2 invoked" }
        return Context1(listOf(Region1.R1))
    }

    @Action
    @Suppress("Unused")
    fun action3(
        userInput: UserInput,
        operationContext: OperationContext,
    ): SpecList1 {
        LOGGER.info { "action3 invoked" }
        return SpecList1(
            listOf(
                Spec1(a = Field1.OPTION_B, b = Mode1.MODE_A)
            )
        )
    }

    @Action
    @Suppress("Unused")
    fun action4(
        userInput: UserInput,
        operationContext: OperationContext,
    ): Type1 {
        LOGGER.info { "action4 invoked" }
        return Type1("USD", "US Dollar")
    }

    @Action
    @Suppress("Unused")
    fun action5(
        userInput: UserInput,
        input1: Context1,
        input2: SpecList1,
        input3: GroupList1,
        input4: SortList1,
        input5: Interval1,
        input6: Type1,
    ): Results1? {
        LOGGER.info { "action5 invoked" }
        return Results1(
            data = mapOf(
                Region1.R1 to Set1(
                    items = listOf(
                        mapOf("OPTION_B" to "1000.0", "total_count" to "1")
                    )
                )
            )
        )
    }

    @Action
    @Suppress("Unused")
    fun action6(
        userInput: UserInput,
        operationContext: OperationContext,
    ): GroupList1 {
        LOGGER.info { "action6 invoked" }
        return GroupList1(listOf(Group1.CAT_C))
    }

    @Action
    @Suppress("Unused")
    fun action7(
        userInput: UserInput,
        operationContext: OperationContext,
    ): SortList1 {
        LOGGER.info { "action7 invoked" }
        return SortList1(
            listOf(
                Sort1(
                    a = Spec1(a = Field1.OPTION_B, b = Mode1.MODE_A),
                    b = false
                )
            )
        )
    }

    @Action(pre = ["condition1"])
    @Suppress("Unused")
    fun action8(
        operationContext: OperationContext,
        userInput: UserInput,
    ): Summary1 {
        LOGGER.info { "action8 invoked" }
        return Summary1("No data available for this workspace.")
    }

    @Action
    @Suppress("Unused")
    fun action9(
        input1: Results1,
        userInput: UserInput,
        input2: Context1,
        input3: SpecList1,
        input4: GroupList1,
        input5: Interval1,
        input6: Type1,
        operationContext: OperationContext,
    ): Summary1 {
        LOGGER.info { "action9 invoked" }
        return Summary1("Sample summary of processed data.")
    }

    @Action
    @Suppress("Unused")
    fun action10(
        userInput: UserInput,
        operationContext: OperationContext,
    ): List1A {
        LOGGER.info { "action10 invoked" }
        return List1A(
            listOf(
                Item1(a = "What is the breakdown by category?"),
                Item1(a = "How does this compare to last period?")
            )
        )
    }

    @Action
    @Suppress("Unused")
    fun action11(
        userInput: UserInput,
        operationContext: OperationContext,
    ): LinkList1 {
        LOGGER.info { "action11 invoked" }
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
        Process and summarize type A metrics data.
        
        This component processes data including various resources. 
        It supports filtering by various attributes.
        
        DEFAULT BEHAVIOR:
        - This is the default handler for standard queries
        - Generic queries without explicit keywords should use this handler
    """,
    )
    @Suppress("Unused")
    fun action12(
        input1: Summary1,
        input2: LinkList1,
        input3: List1A,
    ): Response1 {
        LOGGER.info { "action12 invoked" }
        return Response1(
            version = VERSION_1,
            text = input1.content,
            links = input2.items,
            suggestions = input3.items,
            visual = null,
        )
    }
}
