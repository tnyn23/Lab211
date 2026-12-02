package utils;

import constants.Constants;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class Validation {

    /**
     * Prevents instantiation of the validation utility class.
     */
    private Validation() {
        // Utility class should not be instantiated.
    }

    /**
     * Validates non-empty string input and returns trimmed text.
     */
    public static String parseNonEmptyString(String rawInput)
            throws InvalidInputException {
        String trimmedInput = "";

        // Reject null or whitespace-only text.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY);
        }

        trimmedInput = rawInput.trim();
        return trimmedInput;
    }

    /**
     * Parses an integer and checks inclusive bounds [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Ensure input is non-empty before parsing integer.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Parse string into integer value.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Verify inclusive lower and upper bounds.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Parses a finite double value strictly greater than 0.
     */
    public static double parsePositiveDouble(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedValue = 0.0;

        // Ensure input is non-empty before numeric parsing.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Parse string into double value.
        try {
            parsedValue = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Reject NaN and infinite floating-point literals.
        if (Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Reject zero or negative values.
        if (parsedValue <= Constants.MIN_SALARY) {
            throw new OutOfRangeException(Message.ERROR_SALARY_POSITIVE);
        }

        return parsedValue;
    }

    /**
     * Formats a LocalDate using the dd/MM/yyyy display pattern.
     */
    public static String formatDate(LocalDate targetDate) {
        DateTimeFormatter displayFormatter =
                DateTimeFormatter.ofPattern(Constants.DATE_DISPLAY_PATTERN);
        String formattedDate = "";

        // Format date when non-null.
        if (targetDate != null) {
            formattedDate = targetDate.format(displayFormatter);
        }

        return formattedDate;
    }
}
