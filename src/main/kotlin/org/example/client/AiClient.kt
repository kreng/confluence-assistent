package org.example.client

import io.micronaut.http.annotation.*
import io.micronaut.http.client.annotation.Client
import io.micronaut.validation.Validated
import jakarta.inject.Singleton
import org.example.dto.AiRequest
import org.example.dto.AiResponse

/**
 * HTTP Client for AI (OpenAI-compatible) API.
 */
@Singleton
@Client("\${ai.base-url}")
@Validated
interface AiClient {

    /**
     * Send a chat completion request to the AI API.
     * @param request The chat completion request
     * @return The AI response with generated content
     */
    @Post("/v1/chat/completions")
    fun chatCompletion(@Body request: AiRequest): AiResponse
}
