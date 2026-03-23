package org.example.service

import jakarta.inject.Singleton
import org.example.client.AiClient
import org.example.client.ConfluenceClient
import org.example.config.AiConfig
import org.example.config.ConfluenceConfig
import org.example.dto.*
import org.slf4j.Logger
import org.slf4j.LoggerFactory

/**
 * Service that orchestrates the documentation enhancement process.
 * Fetches a Confluence page, sends it to AI for enhancement, and updates the page.
 */
@Singleton
class DocumentationEnhancementService(
    private val confluenceClient: ConfluenceClient,
    private val aiClient: AiClient,
    private val confluenceConfig: ConfluenceConfig,
    private val aiConfig: AiConfig
) {
    private val log: Logger = LoggerFactory.getLogger(javaClass)

    /**
     * Enhance documentation for a given Confluence page.
     * @param pageId The ID of the page to enhance
     * @param instruction The user's instruction for enhancement
     * @return The enhancement response with new version and URL
     */
    fun enhanceDocumentation(pageId: String, instruction: String): EnhanceResponse {
        log.info("Starting documentation enhancement for pageId: {}, instruction: {}", pageId, instruction)

        try {
            // Step 1: Fetch the current page from Confluence
            val page = confluenceClient.getPage(pageId)
            log.info("Fetched page: {} (version: {})", page.title, page.version.number)

            // Step 2: Prepare the prompt for AI
            val currentContent = page.body.storage.value
            val systemPrompt = "Ты технический писатель. Улучши документацию согласно инструкции. " +
                "Верни только контент в формате HTML совместимом с Confluence Storage Format. " +
                "Без маркдауна, без пояснений."
            
            val userPrompt = "Current content:\n$currentContent\n\nInstruction:\n$instruction"

            // Step 3: Send to AI API
            val aiRequest = AiRequest(
                model = aiConfig.model,
                messages = listOf(
                    AiMessage("system", systemPrompt),
                    AiMessage("user", userPrompt)
                ),
                temperature = 0.7
            )

            val aiResponse = if (aiConfig.mockEnabled) {
                // Mock mode for testing
                log.warn("AI mock mode enabled, using mock response")
                mockAiResponse(currentContent)
            } else {
                aiClient.chatCompletion(aiRequest)
            }

            // Step 4: Extract enhanced content from AI response
            val enhancedContent = aiResponse.choices.firstOrNull()?.message?.content
                ?: throw EnhancementException("AI response did not contain any content")

            log.info("Received enhanced content from AI")

            // Step 5: Update the page in Confluence with incremented version
            val updatedPage = updatePageInConfluence(page, enhancedContent)

            // Step 6: Build response
            val pageUrl = "${confluenceConfig.baseUrl}/wiki/spaces/KEY/pages/${page.id}/${page.title.replace(" ", "+")}"

            return EnhanceResponse(
                status = "success",
                version = updatedPage.version.number,
                url = pageUrl
            )
        } catch (e: Exception) {
            log.error("Error during documentation enhancement", e)
            throw EnhancementException("Failed to enhance documentation: ${e.message}", e)
        }
    }

    /**
     * Update a Confluence page with new content.
     */
    private fun updatePageInConfluence(page: ConfluencePage, newContent: String): ConfluencePage {
        val updateRequest = ConfluenceUpdateRequest(
            id = page.id,
            type = page.type,
            title = page.title,
            version = ConfluenceUpdateRequest.Version(number = page.version.number + 1),
            body = ConfluenceUpdateRequest.Body(
                storage = ConfluenceUpdateRequest.Storage(
                    value = newContent,
                    representation = "storage"
                )
            )
        )

        return confluenceClient.updatePage(page.id, updateRequest)
    }

    /**
     * Mock AI response for testing purposes.
     * Returns the original content with a simple modification.
     */
    private fun mockAiResponse(originalContent: String): AiResponse {
        val mockContent = """$originalContent

<!-- Mock enhancement applied -->
<section data-type="panel"><div class="panelContent"><p><strong>Note:</strong> This content was enhanced by AI (mock mode).</p></div></section>"""
        
        return AiResponse(
            id = "mock-id",
            `object` = "chat.completion",
            created = System.currentTimeMillis(),
            model = aiConfig.model,
            choices = listOf(
                AiChoice(
                    index = 0,
                    message = AiMessage("assistant", mockContent),
                    finishReason = "stop"
                )
            ),
            usage = AiResponse.Usage(
                promptTokens = originalContent.length / 4,
                completionTokens = mockContent.length / 4,
                totalTokens = (originalContent.length + mockContent.length) / 4
            )
        )
    }
}

/**
 * Custom exception for enhancement errors.
 */
class EnhancementException(message: String, cause: Throwable? = null) : RuntimeException(message, cause)
