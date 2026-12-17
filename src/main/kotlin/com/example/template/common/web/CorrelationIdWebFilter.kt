package com.example.template.common.web

import org.springframework.stereotype.Component
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.WebFilter
import org.springframework.web.server.WebFilterChain
import reactor.core.publisher.Mono
import java.util.UUID

/**
 * Propagates a safe correlation id through every HTTP response.
 *
 * The id is deliberately kept in the response even when the request did not
 * provide one, so clients can always include it in support requests and logs.
 */
@Component
class CorrelationIdWebFilter : WebFilter {
    override fun filter(
        exchange: ServerWebExchange,
        chain: WebFilterChain,
    ): Mono<Void> {
        val correlationId =
            exchange.request.headers
                .getFirst(CORRELATION_ID_HEADER)
                ?.takeIf { SAFE_CORRELATION_ID.matches(it) }
                ?: UUID.randomUUID().toString()

        exchange.response.headers.set(CORRELATION_ID_HEADER, correlationId)

        return chain.filter(exchange)
    }

    private companion object {
        const val CORRELATION_ID_HEADER = "X-Correlation-Id"
        val SAFE_CORRELATION_ID = Regex("[A-Za-z0-9._-]{1,100}")
    }
}
