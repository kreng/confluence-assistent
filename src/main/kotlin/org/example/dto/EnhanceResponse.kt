package org.example.dto

import com.fasterxml.jackson.annotation.JsonProperty

/**
 * Response DTO for the enhancement endpoint.
 */
data class EnhanceResponse(
    @JsonProperty("status")
    val status: String,

    @JsonProperty("version")
    val version: Int,

    @JsonProperty("url")
    val url: String
)
