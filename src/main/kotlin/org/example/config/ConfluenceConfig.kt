package org.example.config

import io.micronaut.context.annotation.ConfigurationProperties
import io.micronaut.context.annotation.Property
import jakarta.inject.Singleton
import javax.validation.constraints.NotBlank

/**
 * Configuration properties for Confluence integration.
 * Reads settings from environment variables or application.yml.
 */
@Singleton
@ConfigurationProperties("confluence")
class ConfluenceConfig(
    @Property(name = "confluence.base-url")
    @field:NotBlank
    val baseUrl: String,

    @Property(name = "confluence.email")
    @field:NotBlank
    val email: String,

    @Property(name = "confluence.api-token")
    @field:NotBlank
    val apiToken: String
)
