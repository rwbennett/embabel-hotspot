package com.example.util

import java.time.LocalDate
import java.time.ZoneId
import java.util.Date

/**
 * Calculates the date that is a specified number of days before today.
 *
 * @receiver The number of days to subtract from the current date.
 * @return A java.util.Date instance representing the calculated date.
 */
fun Int.daysAgo(): Date {
    val today = LocalDate.now()
    val resultLocalDate = today.minusDays(this.toLong())
    return Date.from(resultLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())
}
