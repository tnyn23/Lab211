package utils;

import constants.Constants;
import constants.Message;
import exception.DateFormatException;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class Validation {

    /**
     * Prevents instantiation of the validation utility class.
     */
    private Validation() {
        // Utility class should not be instantiated.
    }

    /**
     * Validates that raw input is not null or blank and returns trimmed text.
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
     * Parses an integer and verifies it falls within [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Ensure input is not blank before integer parsing.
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
     * Parses a finite double strictly greater than 0.
     */
    public static double parsePositiveDouble(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedValue = 0.0;

        // Ensure input is not blank before numeric parsing.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Parse string into double value.
        try {
            parsedValue = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Reject NaN or infinite floating-point literals.
        if (Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Reject zero or negative amounts.
        if (parsedValue <= Constants.MIN_AMOUNT) {
            throw new OutOfRangeException(Message.ERROR_AMOUNT_POSITIVE);
        }

        return parsedValue;
    }

    /**
     * Strictly parses a calendar date using dd-MM-uuuu pattern.
     */
    public static LocalDate parseStrictDate(String rawInput)
            throws InvalidInputException, DateFormatException {
        String trimmedInput = "";
        DateTimeFormatter strictFormatter = DateTimeFormatter
                .ofPattern(Constants.DATE_PARSE_PATTERN)
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate parsedDate = null;

        // Ensure input is not blank before parsing date.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Parse calendar date strictly to reject impossible dates like 30-02-2026.
        try {
            parsedDate = LocalDate.parse(trimmedInput, strictFormatter);
        } catch (DateTimeParseException ex) {
            throw new DateFormatException(Message.ERROR_DATE);
        }

        return parsedDate;
    }

    /**
     * Formats a LocalDate using the standard dd-MM-yyyy display pattern.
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
