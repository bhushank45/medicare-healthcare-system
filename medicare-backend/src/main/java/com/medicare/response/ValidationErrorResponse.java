package com.medicare.response;

import java.time.LocalDateTime;
import java.util.Map;

public class ValidationErrorResponse extends ErrorResponse {

    private Map<String, String> errors;

    public ValidationErrorResponse(LocalDateTime timestamp, int status, String message, String path, Map<String, String> errors) {
        super(timestamp, status, message, path);
        this.errors = errors;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}