package org.example.config

import io.micronaut.context.annotation.ConfigurationProperties
import io.micronaut.context.annotation.Property
import jakarta.inject.Singleton
import javax.validation.constraints.NotBlank

/**
 * Configuration properties for AI (OpenAI-compatible) integration.
 * Reads settings from environment variables or application.yml.
 */
@Singleton
@ConfigurationProperties("ai")
class AiConfig(
    @Property(name = "ai.base-url")
    @field:NotBlank
    val baseUrl: String,

    @Property(name = "ai.api-key")
    @field:NotBlank
    val apiKey: String,

    @Property(name = "ai.model")
    @field:NotBlank
    val model: String,

    @Property(name = "ai.mock-enabled", defaultValue = "false")
    val mockEnabled: Boolean = false
)
