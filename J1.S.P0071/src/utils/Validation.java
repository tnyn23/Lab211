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
     * Prevent instantiation of validation utility class.
     */
    private Validation() {
    }

    /**
     * Validates non-empty string input and returns the trimmed value.
     */
    public static String parseNonEmptyString(String rawInput)
            throws InvalidInputException {
        String trimmedInput = "";

        // Reject null or whitespace-only input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY);
        }

        trimmedInput = rawInput.trim();
        return trimmedInput;
    }

    /**
     * Parses an integer within [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Ensure input is not blank before numeric parsing.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Parse string into integer value.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Verify lower and upper numeric bounds.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Parses a task time in [8.0, 17.5] with 0.5-hour increments.
     */
    public static double parsePlanTime(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedTime = 0.0;
        double remainder = 0.0;

        // Ensure input is not blank before parsing double.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Convert trimmed input to double.
        try {
            parsedTime = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Check range [8.0, 17.5].
        if ((parsedTime < Constants.MIN_PLAN_TIME)
                || (parsedTime > Constants.MAX_PLAN_TIME)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        // Check that time is an exact multiple of 0.5.
        remainder = (parsedTime * Constants.TIME_STEP_MULTIPLIER) % 1.0;

        // Reject values that do not fall on a 0.5-hour boundary.
        if (remainder != Constants.ZERO_REMAINDER) {
            throw new InvalidInputException(Message.ERROR_TIME_STEP);
        }

        return parsedTime;
    }

    /**
     * Strictly parses a date string using dd-MM-yyyy format.
     */
    public static LocalDate parseStrictDate(String rawInput)
            throws InvalidInputException, DateFormatException {
        String trimmedInput = "";
        DateTimeFormatter strictFormatter = DateTimeFormatter
                .ofPattern(Constants.DATE_PATTERN)
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate parsedDate = null;

        // Reject blank date strings before parsing.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Parse date strictly so invalid dates like 30-02 are rejected.
        try {
            parsedDate = LocalDate.parse(trimmedInput, strictFormatter);
        } catch (DateTimeParseException ex) {
            throw new DateFormatException(Message.ERROR_DATE);
        }

        return parsedDate;
    }

    /**
     * Normalizes spacing and capitalizes the first letter of each word.
     */
    public static String formatProperName(String rawName) {
        String [] wordArray = rawName.trim().toLowerCase().split("\\s+");
        StringBuilder nameBuilder = new StringBuilder();

        // Capitalize each word and join with a single space.
        for (int index = 0; index < wordArray.length; index++) {
            nameBuilder.append(Character.toUpperCase(wordArray[index].charAt(0)));

            // Append remaining lowercase letters when word has more than 1 char.
            if (wordArray[index].length() > 1) {
                nameBuilder.append(wordArray[index].substring(1));
            }

            // Insert a single space between adjacent words.
            if (index < (wordArray.length - 1)) {
                nameBuilder.append(" ");
            }
        }

        return nameBuilder.toString();
    }
}
