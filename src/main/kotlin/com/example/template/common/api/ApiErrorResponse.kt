package com.example.template.common.api

import java.time.Instant

/**
 * Stable error shape for all HTTP APIs exposed by the service.
 */
data class ApiErrorResponse(
    val timestamp: Instant,
    val status: Int,
    val code: String,
    val message: String,
    val path: String,
    val correlationId: String,
)
