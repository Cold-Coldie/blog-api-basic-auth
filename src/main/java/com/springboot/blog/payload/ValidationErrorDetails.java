package com.springboot.blog.payload;

import java.util.Date;
import java.util.Map;

public class ValidationErrorDetails extends ErrorDetails {
    private Map<String, String> validationErrors;

    public ValidationErrorDetails() {
    }

    public ValidationErrorDetails(Date timestamp, String message, String details, Map<String, String> validationErrors) {
        super(timestamp, message, details);
        this.validationErrors = validationErrors;
    }

    public Map<String, String> getValidationErrors() {
        return validationErrors;
    }
}
