package com.example.template.api.system

import com.example.template.common.web.CorrelationIdWebFilter
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest
import org.springframework.context.annotation.Import
import org.springframework.test.context.TestPropertySource
import org.springframework.test.web.reactive.server.WebTestClient

@WebFluxTest(SystemController::class)
@Import(CorrelationIdWebFilter::class)
@TestPropertySource(properties = ["spring.application.name=test-service"])
class SystemControllerTest {
    @Autowired
    lateinit var webTestClient: WebTestClient

    @Test
    fun `returns service metadata and propagates correlation id`() {
        webTestClient
            .get()
            .uri("/api/v1/system/info")
            .header("X-Correlation-Id", "test-request-123")
            .exchange()
            .expectStatus()
            .isOk
            .expectHeader()
            .valueEquals("X-Correlation-Id", "test-request-123")
            .expectBody()
            .jsonPath("$.service")
            .isEqualTo("test-service")
            .jsonPath("$.status")
            .isEqualTo("UP")
            .jsonPath("$.timestamp")
            .exists()
    }
}
