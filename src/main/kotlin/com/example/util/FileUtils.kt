package com.example.util
import com.example.goal.Component1
import kotlin.time.measureTimedValue

fun readResourceWithElapsedLogging(
    resourcePath: String,
    logger: (String) -> Unit,
): String? {
    val (content, elapsed) =
        measureTimedValue {
            Component1::class.java.getResource(resourcePath)?.readText()
        }
    logger(ElapsedTimeMessage("Read resource $resourcePath", elapsed).toString())
    if (content == null) {
        logger("Resource not found: $resourcePath")
    }
    return content
}
