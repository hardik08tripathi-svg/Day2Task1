package com.example.collections.util;

import com.example.collections.exception.InvalidInputException;

/** Small input-checking helpers that produce clear, human-readable messages. */
public final class Validator {
    private Validator() {}

    public static <T> T requireNonNull(T value, String field) {
        if (value == null) {
            throw new InvalidInputException("'" + field + "' is required but was null.");
        }
        return value;
    }

    public static String requireNonBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new InvalidInputException("'" + field + "' must not be empty.");
        }
        return value.trim();
    }

    public static int requirePositive(int value, String field) {
        if (value <= 0) {
            throw new InvalidInputException("'" + field + "' must be a positive number, but got " + value + ".");
        }
        return value;
    }

    public static double requireInRange(double value, double min, double max, String field) {
        if (Double.isNaN(value) || value < min || value > max) {
            throw new InvalidInputException(
                    "'" + field + "' must be between " + min + " and " + max + ", but got " + value + ".");
        }
        return value;
    }

    public static int parseInt(String raw, String field) {
        requireNonBlank(raw, field);
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("'" + field + "' must be a whole number, but got '" + raw + "'.");
        }
    }

    public static double parseDouble(String raw, String field) {
        requireNonBlank(raw, field);
        try {
            return Double.parseDouble(raw.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("'" + field + "' must be a number, but got '" + raw + "'.");
        }
    }
}
