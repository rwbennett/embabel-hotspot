package com.example.util

import kotlin.time.Duration

/**
 * Standardizes "elapsed time" messages across the application.
 */
class ElapsedTimeMessage(
    val message: String,
    val elapsed: Duration,
) {
    override fun toString(): String = "[Elapsed] $message in ${elapsed.inWholeMilliseconds} ms)"
}
