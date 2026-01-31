package com.example.util

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.asCoroutineDispatcher
import java.util.concurrent.Executors

/**
 * A [CoroutineDispatcher] that uses Java virtual threads for coroutine execution.
 * Virtual threads provide lightweight concurrency, making this dispatcher suitable
 * for tasks that require high scalability and isolation.
 *
 * Backed by [Executors.newVirtualThreadPerTaskExecutor].
 */
val virtualThreadDispatcher: CoroutineDispatcher = Executors.newVirtualThreadPerTaskExecutor().asCoroutineDispatcher()
