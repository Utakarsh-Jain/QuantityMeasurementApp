/*
 * Class Name  : GlobalExceptionHandlerTest
 * Description : Tests centralized REST exception handling in GlobalExceptionHandler
 *               directly and via standalone MockMvc.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.exception;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    // Verifies direct handler responses for measurement, not-found, and generic errors.
    @Test
    void testDirectExceptionHandlers() {
        ResponseEntity<Map<String, Object>> badRequest =
                handler.handleMeasurementException(new QuantityMeasurementException("Invalid unit"));
        assertEquals(HttpStatus.BAD_REQUEST, badRequest.getStatusCode());
        assertNotNull(badRequest.getBody());
        assertEquals(400, badRequest.getBody().get("status"));
        assertEquals("Invalid unit", badRequest.getBody().get("message"));
        assertNotNull(badRequest.getBody().get("timestamp"));

        ResponseEntity<Map<String, Object>> notFound =
                handler.handleNotFoundException(new NoSuchElementException("Not found"));
        assertEquals(HttpStatus.NOT_FOUND, notFound.getStatusCode());
        assertNotNull(notFound.getBody());
        assertEquals(404, notFound.getBody().get("status"));
        assertEquals("Not found", notFound.getBody().get("message"));

        ResponseEntity<Map<String, Object>> serverError =
                handler.handleGenericException(new RuntimeException("Boom"));
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, serverError.getStatusCode());
        assertNotNull(serverError.getBody());
        assertEquals(500, serverError.getBody().get("status"));
        assertEquals("An unexpected error occurred", serverError.getBody().get("message"));
    }

    // Verifies advice integration via MockMvc including MethodArgumentNotValidException.
    @Test
    void testHandlerWithStandaloneMockMvc() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new DummyController())
                .setControllerAdvice(handler)
                .build();

        mockMvc.perform(get("/test/measurement-error"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Bad quantity"));

        mockMvc.perform(get("/test/not-found"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Missing record"));

        mockMvc.perform(get("/test/unexpected"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.message").value("An unexpected error occurred"));

        mockMvc.perform(post("/test/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Request validation failed"))
                .andExpect(jsonPath("$.validationErrors.name").value("Name must not be blank"));
    }

    // Test controller used to trigger exception advice paths through MockMvc.
    @RestController
    static class DummyController {

        @GetMapping("/test/measurement-error")
        public void throwMeasurement() {
            throw new QuantityMeasurementException("Bad quantity");
        }

        @GetMapping("/test/not-found")
        public void throwNotFound() {
            throw new NoSuchElementException("Missing record");
        }

        @GetMapping("/test/unexpected")
        public void throwUnexpected() {
            throw new IllegalStateException("Unexpected");
        }

        @PostMapping("/test/validate")
        public void validate(@RequestBody @Valid DummyRequest request) {
        }
    }

    // Request payload used to verify validation error serialization.
    record DummyRequest(@NotBlank(message = "Name must not be blank") String name) {
    }
}
