
package com.example.model
import kotlinx.serialization.Serializable

const val VERSION_1 = "1.0"
const val MSG_1 = """
Sorry, I can't answer that right now because it's outside my current abilities. 
I can help with queries on data metrics and usage of your resources.
"""
const val MSG_2 = """
Sorry, I can't answer that right now because it's outside my current abilities, but here are some related links that might help.
I can help with queries on data metrics and usage of your resources.
"""
const val MSG_3 = """
Sorry, I'm unable to handle this request at this time. 
You might try another question or check back later.    
"""
const val MSG_4 = """
Sorry, the system is currently undergoing maintenance. You might try another question or check back later.
"""

const val LINK_1 = "https://example.com/docs"
const val TITLE_1 = "Documentation"

@Serializable
data class Link1(
    val a: String,
    val b: String,
)

@Serializable
data class LinkList1(
    val items: List<Link1>,
)

@Serializable
data class Item1(
    val a: String,
)

@Serializable
data class ChartSet1(
    val a: String,
    val b: List<Int>,
)

@Serializable
data class ChartData1(
    val a: List<String>,
    val b: List<ChartSet1>,
    val c: String? = null,
    val d: String? = null,
)

@Serializable
data class Chart1(
    val a: ChartData1,
    val b: String,
    val c: String? = null,
)

/**
 * Response model.
 */
@Serializable
data class Response1(
    val version: String = VERSION_1,
    val text: String,
    val links: List<Link1> = emptyList(),
    val suggestions: List<Item1> = emptyList(),
    val visual: Chart1? = null,
)
