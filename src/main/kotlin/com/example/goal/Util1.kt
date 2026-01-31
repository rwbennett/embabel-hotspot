
package com.example.goal

import mu.KotlinLogging

private val LOGGER = KotlinLogging.logger { }

/**
 * Helper interface for shared operations.
 */
interface Helper1 {
    companion object {
        const val TAG_1 = "component"
        const val TAG_2 = "duration.metric"
        const val TAG_3 = "tool"
        const val TAG_4 = "agent"
    }
}
