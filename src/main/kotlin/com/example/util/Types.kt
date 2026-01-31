
package com.example.util

import kotlinx.serialization.Serializable

interface Value1 {
    val value: String

    fun isEmpty(): Boolean = value.isEmpty()
}

@JvmInline
@Serializable
value class Value2(
    override val value: String = "",
) : Value1 {
    companion object {
        @Suppress("unused")
        fun String.toValue2() = Value2(this)
    }
}

@JvmInline
@Serializable
value class Value3(
    override val value: String = "",
) : Value1 {
    companion object {
        @Suppress("unused")
        fun String.toValue3() = Value3(this)
    }
}
