package org.example.dto

import com.fasterxml.jackson.annotation.JsonProperty

/**
 * DTO for updating a Confluence page.
 */
data class ConfluenceUpdateRequest(
    @JsonProperty("id")
    val id: String,

    @JsonProperty("type")
    val type: String,

    @JsonProperty("title")
    val title: String,

    @JsonProperty("version")
    val version: Version,

    @JsonProperty("body")
    val body: Body
) {
    data class Version(
        @JsonProperty("number")
        val number: Int
    )

    data class Body(
        @JsonProperty("storage")
        val storage: Storage
    )

    data class Storage(
        @JsonProperty("value")
        val value: String,

        @JsonProperty("representation")
        val representation: String = "storage"
    )
}
