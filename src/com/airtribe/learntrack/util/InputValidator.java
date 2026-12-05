package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Helper class for validating console inputs.
 */
public class InputValidator {

    private InputValidator() {
        // Utility class; prevent instantiation
    }

    public static String requireNonEmpty(String value, String fieldName) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public static int requirePositiveInt(int value, String fieldName) throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number.");
        }
        return value;
    }

    public static String validateOptionalEmail(String email) throws InvalidInputException {
        if (email == null || email.trim().isEmpty()) {
            return "";
        }
        String trimmed = email.trim();
        if (!trimmed.contains("@") || !trimmed.contains(".")) {
            throw new InvalidInputException("Invalid email format: " + trimmed);
        }
        return trimmed;
    }
}
