package com.solutions.fluidity.JavaTestIntermediate.exceptions;

import com.solutions.fluidity.JavaTestIntermediate.utils.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler globalExceptionHandler;

    @BeforeEach
    void setUp() {
        globalExceptionHandler = new GlobalExceptionHandler();
    }

    @Test
    void handleIllegalArgumentException_ShouldReturnBadRequest() {
        // Arrange
        String errorMessage = "Invalid input parameter";
        IllegalArgumentException exception = new IllegalArgumentException(errorMessage);

        // Act
        ResponseEntity<ApiResponse> response = globalExceptionHandler.handleIllegalArgumentException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        ApiResponse body = response.getBody();
        assertNotNull(body);
        assertEquals(errorMessage, body.getMessage());
        assertFalse(body.isSuccess());
        assertEquals(HttpStatus.BAD_REQUEST.value(), body.getStatusCode());
    }

    @Test
    void handleRecordNotFoundException_ShouldReturnNotFound() {
        // Arrange
        String errorMessage = "Record not found";
        RecordNotFoundException exception = new RecordNotFoundException(errorMessage);

        // Act
        ResponseEntity<ApiResponse> response = globalExceptionHandler.handleRecordNotFoundException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        
        ApiResponse body = response.getBody();
        assertNotNull(body);
        assertEquals(errorMessage, body.getMessage());
        assertFalse(body.isSuccess());
        assertEquals(HttpStatus.NOT_FOUND.value(), body.getStatusCode());
    }

    @Test
    void handleIllegalArgumentException_WithMessage_ShouldReturnMessageInResponse() {
        // Arrange
        String errorMessage = "too heavy";
        IllegalArgumentException exception = new IllegalArgumentException(errorMessage);

        // Act
        ResponseEntity<ApiResponse> response = globalExceptionHandler.handleIllegalArgumentException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        ApiResponse body = response.getBody();
        assertNotNull(body);
        assertEquals(errorMessage, body.getMessage());
        assertFalse(body.isSuccess());
        assertEquals(HttpStatus.BAD_REQUEST.value(), body.getStatusCode());
    }

    @Test
    void handleRecordNotFoundException_WithNullMessage_ShouldUseDefaultMessage() {
        // Arrange
        RecordNotFoundException exception = new RecordNotFoundException(null);

        // Act
        ResponseEntity<ApiResponse> response = globalExceptionHandler.handleRecordNotFoundException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        
        ApiResponse body = response.getBody();
        assertNotNull(body);
        assertNull(body.getMessage()); // Default message is null for RecordNotFoundException
        assertFalse(body.isSuccess());
        assertEquals(HttpStatus.NOT_FOUND.value(), body.getStatusCode());
    }
}
