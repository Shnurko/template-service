package com.example.template.config

import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.Info
import org.springframework.context.annotation.Configuration

@Configuration
@OpenAPIDefinition(
    info =
        Info(
            title = "Template Service API",
            version = "v1",
            description = "Replace this description when creating a concrete service.",
        ),
)
class OpenApiConfig
