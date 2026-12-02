package utils;

import constants.Constants;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;

public final class Validation {

    /**
     * Prevents instantiation of the validation utility class.
     */
    private Validation() {
        // Utility class constructor intentionally left empty.
    }

    /**
     * Validates non-empty string input and returns the trimmed value.
     */
    public static String parseNonEmptyString(String rawInput)
            throws InvalidInputException {
        String trimmedInput = "";

        // Reject null or whitespace-only text input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY);
        }

        trimmedInput = rawInput.trim();
        return trimmedInput;
    }

    /**
     * Parses an integer strictly within the inclusive [minValue, maxValue] range.
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Ensure input is not blank before numeric parsing.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Convert trimmed input string into an integer.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Check that parsed integer falls inside configured bounds.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_MENU_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Parses a finite double strictly greater than zero for country area.
     */
    public static double parsePositiveDouble(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedValue = 0.0;

        // Ensure input is not blank before numeric parsing.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Convert trimmed input string into a double.
        try {
            parsedValue = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Reject non-finite values such as NaN or Infinity.
        if (Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Verify area value is strictly greater than zero.
        if (parsedValue <= Constants.MIN_TOTAL_AREA) {
            throw new OutOfRangeException(Message.ERROR_POSITIVE_AREA);
        }

        return parsedValue;
    }
}
