package com.example.model

import com.fasterxml.jackson.annotation.JsonIgnore
import com.example.util.Value3
import kotlinx.serialization.Serializable
import java.util.Date

data class Interval1(
    val a: Date,
    val b: Date,
)

data class Type1(
    val a: String,
    val b: String,
)

@Suppress("unused")
enum class Field1 {
    OPTION_A,
    OPTION_B,
    OPTION_C,
}

@Suppress("unused")
enum class Mode1 {
    MODE_A,
    MODE_B,
}

data class Spec1(
    val a: Field1,
    val b: Mode1,
)

data class SpecList1(
    val items: List<Spec1>,
)

@Suppress("unused")
enum class Group1 {
    CAT_A,
    CAT_B,
    CAT_C,
    CAT_D,
    CAT_E,
    CAT_F,
}

data class GroupList1(
    val items: List<Group1>,
)

data class SortList1(
    val items: List<Sort1>,
)

data class Sort1(
    val a: Spec1,
    val b: Boolean,
)

data class Params1(
    val interval: Interval1,
    val type: Type1,
    val token: Value3,
    val specList: SpecList1,
    val groupList: GroupList1,
    val sortList: SortList1?,
    override val limit: Int = 100,
) : Params {
    @get:JsonIgnore
    override val start: Date get() = interval.a

    @get:JsonIgnore
    override val end: Date get() = interval.b

    @get:JsonIgnore
    override val specs: List<Spec1> get() = specList.items

    @get:JsonIgnore
    override val groups: List<Group1> get() = groupList.items

    @get:JsonIgnore
    override val sorts: List<Sort1>? get() = sortList?.items
}

const val COUNT_KEY = "total_count"

@Serializable
data class Set1(
    val items: List<Map<String, String>> = emptyList(),
)

data class Results1(
    val data: Map<Region1, Set1?> = emptyMap(),
)
