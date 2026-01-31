
package com.example.model

import com.embabel.agent.domain.library.HasContent

@Suppress("unused")
enum class Region1(
    val a: String,
    val b: String,
) {
    R1("us-west-2", "Region 1"),
    R2("eu-central-1", "Region 2"),
    R3("ap-northeast-1", "Region 3"),
    R4("eu-west-2", "Region 4"),
    ;

    fun toKey1() = this.a.replace("-", "_").lowercase()

    fun toKey2() = this.name.replace("_", "-").lowercase()
}

data class Context1(
    val items: Collection<Region1>,
)

data class Summary1(
    override val content: String,
) : HasContent

data class List1(
    val items: List<Item1>,
)

data class List1A(
    val items: List<Item1>,
)
