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
     * Validates non-empty string input and returns the trimmed value.
     */
    public static String parseNonEmptyString(String rawInput)
            throws InvalidInputException {
        String trimmedInput = "";

        // Reject null or whitespace-only strings.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY);
        }

        trimmedInput = rawInput.trim();
        return trimmedInput;
    }

    /**
     * Parses an integer and verifies that it falls within [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Reject blank strings before integer conversion.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Convert trimmed string to integer value.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Verify lower and upper numeric limits.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Parses an optional integer (returns null when input is blank).
     */
    public static Integer parseOptionalIntInRange(String rawInput, int minValue,
            int maxValue) throws InvalidInputException, OutOfRangeException {
        int parsedNumber = 0;

        // Return null when user leaves optional update field blank.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            return null;
        }

        // Validate numeric value when user enters a replacement.
        parsedNumber = Validation.parseIntInRange(rawInput, minValue, maxValue);
        return Integer.valueOf(parsedNumber);
    }

    /**
     * Normalizes spacing and capitalizes the first letter of each word.
     */
    public static String formatProperText(String rawText) {
        String [] wordArray = rawText.trim().toLowerCase().split("\\s+");
        StringBuilder textBuilder = new StringBuilder();

        // Capitalize every word and separate by a single space.
        for (int index = 0; index < wordArray.length; index++) {
            textBuilder.append(Character.toUpperCase(wordArray[index].charAt(0)));

            // Append remaining lowercase letters when word has more than 1 char.
            if (wordArray[index].length() > 1) {
                textBuilder.append(wordArray[index].substring(1));
            }

            // Insert single space between adjacent words.
            if (index < (wordArray.length - 1)) {
                textBuilder.append(" ");
            }
        }

        return textBuilder.toString();
    }
}
