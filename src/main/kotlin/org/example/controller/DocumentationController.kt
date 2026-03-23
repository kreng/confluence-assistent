package org.example.controller

import io.micronaut.http.HttpResponse
import io.micronaut.http.annotation.*
import io.micronaut.validation.Validated
import jakarta.inject.Singleton
import javax.validation.Valid
import org.example.dto.EnhanceRequest
import org.example.dto.EnhanceResponse
import org.example.service.DocumentationEnhancementService
import org.slf4j.Logger
import org.slf4j.LoggerFactory

/**
 * Controller for documentation enhancement operations.
 * Provides endpoint to enhance Confluence pages using AI.
 */
@Singleton
@Controller("/api/v1")
@Validated
class DocumentationController(
    private val enhancementService: DocumentationEnhancementService
) {
    private val log: Logger = LoggerFactory.getLogger(javaClass)

    /**
     * Enhance documentation for a Confluence page.
     * @param request The enhancement request containing pageId and instruction
     * @return The enhancement response with status, version, and URL
     */
    @Post("/enhance")
    fun enhanceDocumentation(@Body @Valid request: EnhanceRequest): HttpResponse<EnhanceResponse> {
        log.info("Received enhancement request for pageId: {}", request.pageId)

        val response = enhancementService.enhanceDocumentation(request.pageId, request.instruction)

        return HttpResponse.ok(response)
            .header("X-Enhancement-Version", response.version.toString())
    }
}
