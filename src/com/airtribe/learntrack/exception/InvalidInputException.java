package com.airtribe.learntrack.exception;

/**
 * Thrown when user input fails validation rules (e.g., blank fields, negative numbers).
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
