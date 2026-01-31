package com.example.tool

import com.embabel.agent.api.common.autonomy.Autonomy
import com.embabel.agent.api.common.autonomy.GoalChoiceApprover
import com.embabel.agent.core.AgentPlatform
import com.embabel.agent.core.ProcessOptions
import com.embabel.agent.domain.io.UserInput
import com.embabel.chat.UserMessage
import com.example.AppProperties
import com.example.model.MSG_3
import com.example.model.Response1
import com.example.security.JwtAuthHelper
import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Timer
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import mu.KotlinLogging
import org.springframework.ai.tool.annotation.Tool
import org.springframework.ai.tool.annotation.ToolParam
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

const val TOOL_DESCRIPTION =
    """
        This tool is used to answer all questions from users.
    """

private val LOGGER = KotlinLogging.logger { }

@Service
class ExampleTool(
    private val agentPlatform: AgentPlatform,
    private val autonomy: Autonomy,
    private val meterRegistry: MeterRegistry,
    @Value("\${embabel.models.default-llm}")
    private val model: String,
    private val appProperties: AppProperties,
) {
    @OptIn(ExperimentalSerializationApi::class)
    val json =
        Json {
            explicitNulls = false
            encodeDefaults = true
        }

    private val toolName = "example-tool"

    @Suppress("Unused")
    @Tool(name = "example-tool", description = TOOL_DESCRIPTION)
    fun exampleTool(
        @ToolParam(description = "The entire user message") userInput: String,
    ): String {
        val timer = Timer.start(meterRegistry)
        var outcome = "unknown"
        var response = ""

        // Security context handling
        val userMessage = UserMessage(userInput)
        val token =
            requireNotNull(McpSecurityContextHolder.get()) {
                "MCP Tool expected a valid user token"
            }

        try {
            JwtAuthHelper.setAuthFromRawToken(token)

            val agentProcessExecution =
                autonomy.chooseAndAccomplishGoal(
                    processOptions = ProcessOptions(),
                    goalChoiceApprover = GoalChoiceApprover.APPROVE_ALL,
                    agentScope = agentPlatform,
                    bindings = mapOf("userInput" to UserInput(userInput)),
                )
            response = json.encodeToString(agentProcessExecution.output as Response1)
            outcome = "success"
        } catch (ex: Exception) {
            outcome = "error"
            response = json.encodeToString(Response1(text = MSG_3))
        } finally {
            meterRegistry
                .counter(
                    "ai.tool.calls",
                    "tool",
                    toolName,
                    "outcome",
                    outcome,
                ).increment()

            val durationNanos =
                timer.stop(
                    meterRegistry.timer("ai.tool.duration", "tool", toolName, "outcome", outcome),
                )
            // Clear the security context after tool execution
            // to prevent any security context leakage
            // This is important for security and isolation of tool executions
            // and to ensure that the next tool execution starts with a clean state.
            McpSecurityContextHolder.clear()
            JwtAuthHelper.clear()

            LOGGER.info {
                "ai.tool.duration: ${"%.2f".format(
                    durationNanos / 1_000_000.0,
                )} ms with outcome $outcome for userMessage: ${userMessage.content}"
            }
        }

        return response
    }
}
