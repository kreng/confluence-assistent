package org.example.dto

import com.fasterxml.jackson.annotation.JsonProperty

/**
 * DTO for AI API request message.
 */
data class AiMessage(
    val role: String,
    val content: String
)

/**
 * DTO for AI API request body.
 */
data class AiRequest(
    val model: String,
    val messages: List<AiMessage>,
    @JsonProperty("temperature")
    val temperature: Double = 0.7
)

/**
 * DTO for AI API response choice.
 */
data class AiChoice(
    val index: Int,
    val message: AiMessage,
    val finishReason: String
)

/**
 * DTO for AI API response body.
 */
data class AiResponse(
    val id: String,
    val `object`: String,
    val created: Long,
    val model: String,
    val choices: List<AiChoice>,
    val usage: Usage
) {
    data class Usage(
        val promptTokens: Int,
        val completionTokens: Int,
        val totalTokens: Int
    )
}
