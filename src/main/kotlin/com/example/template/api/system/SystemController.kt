package com.example.template.api.system

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.beans.factory.annotation.Value
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono
import java.time.Instant

@RestController
@RequestMapping("/api/v1/system")
@Tag(name = "System")
class SystemController(
    @Value("\${spring.application.name}") private val applicationName: String,
) {
    @GetMapping("/info")
    @Operation(summary = "Returns basic service metadata")
    fun info(): Mono<SystemInfoResponse> =
        Mono.just(
            SystemInfoResponse(
                service = applicationName,
                status = "UP",
                timestamp = Instant.now(),
            ),
        )
}

data class SystemInfoResponse(
    val service: String,
    val status: String,
    val timestamp: Instant,
)
