package org.example.exception

import io.micronaut.context.annotation.Primary
import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpResponse
import io.micronaut.http.HttpStatus
import io.micronaut.http.annotation.*
import io.micronaut.http.server.exceptions.ExceptionHandler
import jakarta.inject.Singleton
import org.example.dto.EnhanceResponse
import org.slf4j.Logger
import org.slf4j.LoggerFactory

/**
 * Global exception handler for the application.
 * Catches all exceptions and returns appropriate HTTP responses.
 */
@Singleton
@Primary
class GlobalExceptionHandler : ExceptionHandler<Throwable, HttpResponse<*>> {

    private val log: Logger = LoggerFactory.getLogger(javaClass)

    override fun handle(request: HttpRequest<*>, exception: Throwable): HttpResponse<*> {
        log.error("Unhandled exception occurred", exception)

        return when (exception) {
            is org.example.service.EnhancementException -> {
                val body = mapOf("error" to "Enhancement failed", "message" to exception.message)
                HttpResponse.status<MutableMap<String, String>>(HttpStatus.BAD_REQUEST)
                    .body(body)
            }
            is io.micronaut.http.exceptions.HttpStatusException -> {
                HttpResponse.status<MutableMap<String, String>>(exception.status)
                    .body(mapOf("error" to exception.status.reason, "message" to exception.message))
            }
            else -> {
                val body = mapOf("error" to "Internal server error", "message" to "An unexpected error occurred")
                HttpResponse.status<MutableMap<String, String>>(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(body)
            }
        }
    }
}
