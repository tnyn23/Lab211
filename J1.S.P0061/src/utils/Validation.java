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
     * Validates non-empty string input and returns its trimmed value.
     */
    public static String parseNonEmptyString(String rawInput)
            throws InvalidInputException {
        String trimmedInput = "";

        // Reject null or whitespace-only input text.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY);
        }

        trimmedInput = rawInput.trim();
        return trimmedInput;
    }

    /**
     * Parses a finite double strictly greater than zero.
     */
    public static double parsePositiveDouble(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedValue = 0.0;

        // Ensure raw string is non-empty before numeric parsing.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Parse numeric string into a double value.
        try {
            parsedValue = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_NUMBER);
        }

        // Reject non-finite values such as NaN or Infinity.
        if (Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
            throw new InvalidInputException(Message.ERROR_NUMBER);
        }

        // Verify that the dimension is strictly greater than zero.
        if (parsedValue <= Constants.MIN_POSITIVE_VALUE) {
            throw new OutOfRangeException(Message.ERROR_POSITIVE);
        }

        return parsedValue;
    }

    /**
     * Checks whether three lengths satisfy positivity and triangle inequality.
     */
    public static boolean isValidTriangle(
            double firstSide,
            double secondSide,
            double thirdSide) {
        boolean isPositive = false;
        boolean satisfiesInequality = false;

        // Confirm all three side lengths are strictly positive.
        isPositive = (firstSide > Constants.MIN_POSITIVE_VALUE)
                && (secondSide > Constants.MIN_POSITIVE_VALUE)
                && (thirdSide > Constants.MIN_POSITIVE_VALUE);

        // Confirm sum of any two sides is strictly greater than the third side.
        satisfiesInequality = ((firstSide + secondSide) > thirdSide)
                && ((firstSide + thirdSide) > secondSide)
                && ((secondSide + thirdSide) > firstSide);

        return (isPositive && satisfiesInequality);
    }
}
