
package com.example.model

import java.util.Date

/**
 * Common interface for parameters.
 */
interface Params {
    val start: Date
    val end: Date
    val specs: List<Spec1>
    val groups: List<Enum<*>>
    val sorts: List<Sort1>?
    val limit: Int
}
