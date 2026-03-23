package org.example.dto

import com.fasterxml.jackson.annotation.JsonProperty

/**
 * DTO representing a Confluence page structure.
 */
data class ConfluencePage(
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
        val number: Int,

        @JsonProperty("when")
        val `when`: String,

        @JsonProperty("by")
        val by: User? = null
    )

    data class User(
        @JsonProperty("accountId")
        val accountId: String,

        @JsonProperty("displayName")
        val displayName: String,

        @JsonProperty("profilePicture")
        val profilePicture: ProfilePicture? = null
    )

    data class ProfilePicture(
        @JsonProperty("path")
        val path: String,

        @JsonProperty("width")
        val width: Int,

        @JsonProperty("height")
        val height: Int,

        @JsonProperty("isDefault")
        val isDefault: Boolean
    )

    data class Body(
        @JsonProperty("storage")
        val storage: Storage
    )

    data class Storage(
        @JsonProperty("value")
        val value: String,

        @JsonProperty("representation")
        val representation: String
    )
}
