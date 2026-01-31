package com.example.util

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ArrayNode
import com.fasterxml.jackson.databind.node.TextNode
import org.springframework.ai.model.ModelOptionsUtils.OBJECT_MAPPER

fun wrapParametersAsJson(
    parameterName: String,
    parameters: Any,
): String {
    val parametersNode = OBJECT_MAPPER.valueToTree<JsonNode>(parameters)
    val wrappedParametersNode =
        OBJECT_MAPPER.createObjectNode().apply {
            set<JsonNode>(parameterName, parametersNode)
        }
    return OBJECT_MAPPER.writeValueAsString(wrappedParametersNode)
}

@Suppress("Unused")
inline fun <reified T> printTypeName() {
    println("The type is: ${T::class.simpleName}")
}

inline fun <reified T> parseToolResponse(replyString: String) =
    runCatching {
        val parsedJsonNode = extractJsonNodeFromResponse(replyString) ?: return null
        OBJECT_MAPPER.readValue(parsedJsonNode.toString(), T::class.java)
    }.getOrNull()

fun extractJsonNodeFromResponse(replyString: String): JsonNode? {
    return runCatching {
        val replyArray = OBJECT_MAPPER.readTree(replyString) as? ArrayNode ?: return null
        val firstReply = replyArray.firstOrNull() ?: return null
        val textContent = (firstReply["text"] as? TextNode)?.asText() ?: return null
        OBJECT_MAPPER.readTree(textContent)
    }.getOrNull()
}
