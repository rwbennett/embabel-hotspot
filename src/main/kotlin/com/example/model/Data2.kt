
package com.example.model

import com.embabel.agent.domain.library.HasContent
import com.fasterxml.jackson.annotation.JsonIgnore
import com.example.util.Value3
import java.util.Date

data class Interval2(
    val a: Date,
    val b: Date,
)

data class SpecList2(
    val items: List<Spec1>,
)

@Suppress("unused")
enum class Field2 {
    CAT_A,
    CAT_B,
    CAT_C,
    CAT_D,
    CAT_E,
}

data class FieldList2(
    val items: List<Field2>,
)

data class SortList2(
    val items: List<Sort1>,
)

data class Params2(
    val interval: Interval2,
    val token: Value3,
    val specList: SpecList2,
    val fieldList: FieldList2,
    val sortList: SortList2?,
    override val limit: Int = 100,
) : Params {
    @get:JsonIgnore
    override val start: Date get() = interval.a

    @get:JsonIgnore
    override val end: Date get() = interval.b

    @get:JsonIgnore
    override val specs: List<Spec1> get() = specList.items

    @get:JsonIgnore
    override val groups: List<Enum<*>> get() = fieldList.items

    @get:JsonIgnore
    override val sorts: List<Sort1>? get() = sortList?.items
}

data class Results2(
    val data: Map<Region1, Set1?> = emptyMap(),
)

data class Summary2(
    override val content: String,
) : HasContent

data class Context2(
    val items: Collection<Region1>,
)

data class Suggestions2(
    val items: List<Item1>,
)
