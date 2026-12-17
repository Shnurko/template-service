package com.example.template.common.api

import jakarta.validation.ConstraintViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.bind.support.WebExchangeBindException
import org.springframework.web.server.ServerWebExchange

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(WebExchangeBindException::class)
    fun handleValidation(
        exception: WebExchangeBindException,
        exchange: ServerWebExchange,
    ): ResponseEntity<ApiErrorResponse> {
        val message =
            exception.fieldErrors
                .joinToString(", ") { "${it.field}: ${it.defaultMessage ?: "invalid value"}" }

        return errorResponse(
            status = HttpStatus.BAD_REQUEST,
            code = "VALIDATION_ERROR",
            message = message.ifBlank { "Request validation failed" },
            exchange = exchange,
        )
    }

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolation(
        exception: ConstraintViolationException,
        exchange: ServerWebExchange,
    ): ResponseEntity<ApiErrorResponse> =
        errorResponse(
            status = HttpStatus.BAD_REQUEST,
            code = "VALIDATION_ERROR",
            message = exception.constraintViolations.joinToString(", ") { it.message },
            exchange = exchange,
        )

    @ExceptionHandler(Exception::class)
    fun handleUnexpected(exchange: ServerWebExchange): ResponseEntity<ApiErrorResponse> =
        errorResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR,
            code = "INTERNAL_ERROR",
            message = "Unexpected server error",
            exchange = exchange,
        )

    private fun errorResponse(
        status: HttpStatus,
        code: String,
        message: String,
        exchange: ServerWebExchange,
    ): ResponseEntity<ApiErrorResponse> {
        val correlationId =
            exchange.response.headers.getFirst(CORRELATION_ID_HEADER)
                ?: exchange.request.headers.getFirst(CORRELATION_ID_HEADER)
                ?: "unknown"

        return ResponseEntity.status(status).body(
            ApiErrorResponse(
                timestamp = java.time.Instant.now(),
                status = status.value(),
                code = code,
                message = message,
                path = exchange.request.path.value(),
                correlationId = correlationId,
            ),
        )
    }

    private companion object {
        const val CORRELATION_ID_HEADER = "X-Correlation-Id"
    }
}
