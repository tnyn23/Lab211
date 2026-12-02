package utils;

import constants.Constants;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Locale;
import java.util.ResourceBundle;

public final class Validation {

    /**
     * Prevents instantiation of this validation utility class.
     */
    private Validation() {
        // Utility class constructor intentionally kept private.
    }

    /**
     * Loads a localized message from the resource bundle for the given locale.
     */
    public static String getLocalizedMessage(Locale targetLocale, String messageKey) {
        Locale effectiveLocale = targetLocale;
        ResourceBundle messageBundle = null;

        // Default to English locale if caller did not provide one.
        if (effectiveLocale == null) {
            effectiveLocale = Locale.forLanguageTag(Constants.LOCALE_ENGLISH);
        }

        // Resolve bundle for target locale and fetch localized message.
        messageBundle = ResourceBundle.getBundle(Constants.BUNDLE_BASE_NAME, effectiveLocale);
        return messageBundle.getString(messageKey);
    }

    /**
     * Parses a raw string into an integer and verifies inclusive range bounds.
     */
    public static int parseIntegerInRange(
            String rawInput,
            int minValue,
            int maxValue,
            String rangeErrorMessage) throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedValue = 0;

        // Reject null or blank menu choice input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Parse string into integer value.
        try {
            parsedValue = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INVALID_INTEGER);
        }

        // Enforce inclusive lower and upper bounds.
        if ((parsedValue < minValue) || (parsedValue > maxValue)) {
            throw new OutOfRangeException(rangeErrorMessage);
        }

        return parsedValue;
    }

    /**
     * Validates that the account number consists of exactly 10 digits.
     */
    public static String validateAccountNumber(
            String rawInput,
            Locale targetLocale) throws InvalidInputException {
        String trimmedInput = "";
        String errorMessage = "";

        // Reject null or blank input with localized error message.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_EMPTY);
            throw new InvalidInputException(errorMessage);
        }

        trimmedInput = rawInput.trim();

        // Verify account number matches exact 10-digit pattern.
        if (!trimmedInput.matches(Constants.ACCOUNT_REGEX)) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_ACCOUNT);
            throw new InvalidInputException(errorMessage);
        }

        return trimmedInput;
    }

    /**
     * Validates that password is 8-31 chars containing both letters and digits.
     */
    public static String validatePassword(
            String rawInput,
            Locale targetLocale) throws InvalidInputException {
        String errorMessage = "";

        // Reject null or blank password input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_EMPTY);
            throw new InvalidInputException(errorMessage);
        }

        // Verify password length (8-31) and alphanumeric letter+digit composition.
        if (!rawInput.matches(Constants.PASSWORD_REGEX)) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_PASSWORD);
            throw new InvalidInputException(errorMessage);
        }

        return rawInput;
    }

    /**
     * Validates that user captcha input matches the generated captcha exactly.
     */
    public static String validateCaptcha(
            String rawInput,
            String expectedCaptcha,
            Locale targetLocale) throws InvalidInputException {
        String trimmedInput = "";
        String errorMessage = "";

        // Reject null or blank captcha input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_EMPTY);
            throw new InvalidInputException(errorMessage);
        }

        trimmedInput = rawInput.trim();

        // Require exact case-sensitive match against generated captcha string.
        if ((expectedCaptcha == null) || !trimmedInput.equals(expectedCaptcha)) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_CAPTCHA);
            throw new InvalidInputException(errorMessage);
        }

        return trimmedInput;
    }
}
