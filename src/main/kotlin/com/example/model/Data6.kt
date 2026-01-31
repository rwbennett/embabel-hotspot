
package com.example.model

/**
 * Stats model.
 */
data class Stats1(
    val a: String,
    val b: List<String>,
    val c: Int,
    val d: Double,
    val e: Int,
    val f: Int,
    val g: Int,
    val h: List<Stats2>,
)

/**
 * Detail model.
 */
data class Stats2(
    val a: Int,
    val b: String?,
    val c: String?,
    val d: Long?,
    val e: Int?,
    val f: Int?,
    val g: Int?,
    val h: String?,
    val i: Double?,
)
