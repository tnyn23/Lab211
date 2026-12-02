package utils;

import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;

public final class Validation {

    /**
     * Prevent instantiation of validation utility class.
     */
    private Validation() {
    }

    /**
     * Parses a raw string into an integer after checking for blank input.
     */
    public static int parseInt(String rawInput) throws InvalidInputException {
        int parsedNumber = 0;
        String trimmedInput = "";

        // Reject null or blank strings before parsing.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Convert trimmed string to integer and wrap format errors.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INVALID_INTEGER);
        }

        return parsedNumber;
    }

    /**
     * Parses an integer and verifies that it falls within [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        int parsedNumber = 0;

        // Parse integer using the base parser method.
        parsedNumber = Validation.parseInt(rawInput);

        // Validate lower and upper bounds.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_OUT_OF_RANGE);
        }

        return parsedNumber;
    }
}
