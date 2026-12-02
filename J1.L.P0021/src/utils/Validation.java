package utils;

import constants.Constants;
import constants.CourseName;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;

public final class Validation {

    /**
     * Prevents instantiation of this validation utility class.
     */
    private Validation() {
        // Utility class constructor intentionally kept private.
    }

    /**
     * Parses raw text into an integer and enforces inclusive range bounds.
     */
    public static int parseIntegerInRange(
            String rawInput,
            int minValue,
            int maxValue,
            String rangeErrorMessage) throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedValue = 0;

        // Reject null or blank input string.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Parse numeric text into an integer.
        try {
            parsedValue = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INVALID_INTEGER);
        }

        // Enforce inclusive lower and upper range limits.
        if ((parsedValue < minValue) || (parsedValue > maxValue)) {
            throw new OutOfRangeException(rangeErrorMessage);
        }

        return parsedValue;
    }

    /**
     * Validates and normalizes a student Id.
     */
    public static String validateStudentId(String rawInput) throws InvalidInputException {
        String trimmedInput = "";

        // Reject null or blank student Id input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Verify student Id matches allowed length and character set.
        if (!trimmedInput.matches(Constants.STUDENT_ID_REGEX)) {
            throw new InvalidInputException(Message.ERROR_INVALID_ID);
        }

        return trimmedInput;
    }

    /**
     * Validates and normalizes a student full name.
     */
    public static String validateStudentName(String rawInput) throws InvalidInputException {
        String normalizedInput = "";

        // Reject null or blank student name input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        normalizedInput = rawInput.trim().replaceAll("\\s+", " ");

        // Verify normalized name matches alphabetic naming pattern.
        if (!normalizedInput.matches(Constants.STUDENT_NAME_REGEX)) {
            throw new InvalidInputException(Message.ERROR_INVALID_NAME);
        }

        return normalizedInput;
    }

    /**
     * Validates and normalizes a semester code.
     */
    public static String validateSemester(String rawInput) throws InvalidInputException {
        String trimmedInput = "";

        // Reject null or blank semester input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Verify semester matches alphanumeric length and format rules.
        if (!trimmedInput.matches(Constants.SEMESTER_REGEX)) {
            throw new InvalidInputException(Message.ERROR_INVALID_SEMESTER);
        }

        return trimmedInput;
    }

    /**
     * Validates an optional semester input, returning empty string when blank.
     */
    public static String validateOptionalSemester(
            String rawInput) throws InvalidInputException {
        // Allow blank input so single-record students can auto-resolve.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            return "";
        }

        return Validation.validateSemester(rawInput);
    }

    /**
     * Parses a course choice (1-3) into its corresponding CourseName enum.
     */
    public static CourseName validateCourseChoice(
            String rawInput) throws InvalidInputException, OutOfRangeException {
        int courseChoice = 0;
        CourseName resolvedCourse = null;

        // Parse integer selection within valid course choice range.
        courseChoice = Validation.parseIntegerInRange(
                rawInput,
                Constants.MIN_COURSE_CHOICE,
                Constants.MAX_COURSE_CHOICE,
                Message.ERROR_COURSE_RANGE);

        resolvedCourse = CourseName.fromChoice(courseChoice);

        // Guard against unexpected unmapped choice value.
        if (resolvedCourse == null) {
            throw new OutOfRangeException(Message.ERROR_COURSE_RANGE);
        }

        return resolvedCourse;
    }

    /**
     * Parses an optional course choice, returning null when input is blank.
     */
    public static CourseName validateOptionalCourseChoice(
            String rawInput) throws InvalidInputException, OutOfRangeException {
        // Allow blank input so single-record students can auto-resolve.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            return null;
        }

        return Validation.validateCourseChoice(rawInput);
    }

    /**
     * Validates an Update (U) or Delete (D) action choice.
     */
    public static String validateActionChoice(String rawInput) throws InvalidInputException {
        String normalizedInput = "";

        // Reject null or blank action choice.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        normalizedInput = rawInput.trim().toUpperCase();

        // Accept only U or D action codes.
        if (!normalizedInput.equals(Constants.ACTION_UPDATE)
                && !normalizedInput.equals(Constants.ACTION_DELETE)) {
            throw new InvalidInputException(Message.ERROR_INVALID_ACTION);
        }

        return normalizedInput;
    }

    /**
     * Validates a Yes (Y) or No (N) confirmation choice.
     */
    public static String validateYesNoChoice(String rawInput) throws InvalidInputException {
        String normalizedInput = "";

        // Reject null or blank confirmation input.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        normalizedInput = rawInput.trim().toUpperCase();

        // Accept only Y or N confirmation codes.
        if (!normalizedInput.equals(Constants.CHOICE_YES)
                && !normalizedInput.equals(Constants.CHOICE_NO)) {
            throw new InvalidInputException(Message.ERROR_INVALID_YES_NO);
        }

        return normalizedInput;
    }
}
