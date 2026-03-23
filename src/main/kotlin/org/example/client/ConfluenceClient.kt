package org.example.client

import io.micronaut.http.annotation.*
import io.micronaut.http.client.annotation.Client
import io.micronaut.validation.Validated
import jakarta.inject.Singleton
import org.example.dto.ConfluencePage
import org.example.dto.ConfluenceUpdateRequest

/**
 * HTTP Client for Confluence API.
 * Uses Basic Authentication with email and API token.
 */
@Singleton
@Client("\${confluence.base-url}")
@Validated
interface ConfluenceClient {

    /**
     * Get a Confluence page by ID with expanded content and version information.
     * @param pageId The ID of the page to retrieve
     * @return The Confluence page object
     */
    @Get("/wiki/rest/api/content/{pageId}?expand=body.storage,version")
    fun getPage(pageId: String): ConfluencePage

    /**
     * Update a Confluence page.
     * @param pageId The ID of the page to update
     * @param request The update request body
     * @return The updated Confluence page object
     */
    @Put("/wiki/rest/api/content/{pageId}")
    fun updatePage(
        @PathVariable pageId: String,
        @Body request: ConfluenceUpdateRequest
    ): ConfluencePage
}
