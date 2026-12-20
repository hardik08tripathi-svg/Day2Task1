package com.example.collections.exception;

/** Thrown whenever the caller supplies bad input. The message is meant to be shown to the user as-is. */
public class InvalidInputException extends IllegalArgumentException {
    public InvalidInputException(String message) {
        super(message);
    }
}
