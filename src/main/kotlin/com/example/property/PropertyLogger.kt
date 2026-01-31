
package com.example.property

import com.example.AppProperties
import jakarta.annotation.PostConstruct
import mu.KotlinLogging
import org.springframework.stereotype.Component
import kotlin.math.min

private val kLogger = KotlinLogging.logger {}

@Component
class PropertyLogger(
    val appProperties: AppProperties,
    val deploymentProperties: DeploymentProperties,
) {
    @PostConstruct
    fun postConstruct() {
        val propertyString =
            listOf(
                deploymentProperties.outputMap("deployment"),
                appProperties.outputMap("app"),
            ).flatMap { it.entries }
                .sortedWith(compareBy(PropertyComparator) { it.key })
                .joinToString("\n") { "  ${it.key}=${it.value}" }

        kLogger.info { "Properties ==>\n$propertyString" }
    }
}

val PropertyComparator =
    Comparator<String> { a, b ->
        val aList = a.split(".")
        val bList = b.split(".")

        if (aList.size != bList.size) return@Comparator if (aList.size < bList.size) -1 else 1

        (0..<min(aList.size, bList.size)).forEach {
            val cmp = aList[it].compareTo(bList[it])
            if (cmp != 0) return@Comparator if (cmp < 0) -1 else 1
        }

        0
    }
