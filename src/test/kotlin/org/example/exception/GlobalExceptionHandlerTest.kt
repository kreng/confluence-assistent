package org.example.exception

import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpStatus
import io.micronaut.http.exceptions.HttpStatusException
import org.example.service.EnhancementException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test

class GlobalExceptionHandlerTest {

    private val handler = GlobalExceptionHandler()

    @Test
    fun `handle should return bad request for EnhancementException`() {
        val exception = EnhancementException("Test enhancement error")
        val request = HttpRequest.GET<Any>("/test")
        
        val response = handler.handle(request, exception)
        
        assertEquals(HttpStatus.BAD_REQUEST, response.status)
        val body = response.body() as Map<String, String>
        assertNotNull(body)
        assertEquals("Enhancement failed", body["error"])
        assertEquals("Test enhancement error", body["message"])
    }

    @Test
    fun `handle should return bad request for EnhancementException with empty message`() {
        val exception = EnhancementException("")
        val request = HttpRequest.GET<Any>("/test")
        
        val response = handler.handle(request, exception)
        
        assertEquals(HttpStatus.BAD_REQUEST, response.status)
        val body = response.body() as Map<String, String>
        assertNotNull(body)
        assertEquals("Enhancement failed", body["error"])
        assertEquals("", body["message"])
    }

    @Test
    fun `handle should return status from HttpStatusException`() {
        val status = HttpStatus.NOT_FOUND
        val exception = HttpStatusException(status, "Resource not found")
        val request = HttpRequest.GET<Any>("/test")
        
        val response = handler.handle(request, exception)
        
        assertEquals(status, response.status)
        val body = response.body() as Map<String, String>
        assertNotNull(body)
        assertEquals(status.reason, body["error"])
        assertEquals("Resource not found", body["message"])
    }

    @Test
    fun `handle should return internal server error for other exceptions`() {
        val exception = RuntimeException("Unexpected error")
        val request = HttpRequest.GET<Any>("/test")
        
        val response = handler.handle(request, exception)
        
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.status)
        val body = response.body() as Map<String, String>
        assertNotNull(body)
        assertEquals("Internal server error", body["error"])
        assertEquals("An unexpected error occurred", body["message"])
    }

    @Test
    fun `handle should return internal server error for other exceptions with empty message`() {
        val exception = RuntimeException("")
        val request = HttpRequest.GET<Any>("/test")
        
        val response = handler.handle(request, exception)
        
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.status)
        val body = response.body() as Map<String, String>
        assertNotNull(body)
        assertEquals("Internal server error", body["error"])
        assertEquals("", body["message"])
    }
}
