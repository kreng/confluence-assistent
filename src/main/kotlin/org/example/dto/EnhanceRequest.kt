package org.example.dto

import com.fasterxml.jackson.annotation.JsonProperty
import javax.validation.constraints.NotBlank

/**
 * Request DTO for the enhancement endpoint.
 */
data class EnhanceRequest(
    @field:NotBlank
    @JsonProperty("pageId")
    val pageId: String,

    @field:NotBlank
    @JsonProperty("instruction")
    val instruction: String
)
