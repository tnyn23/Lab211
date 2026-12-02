package constants;

public final class Message {

    public static final String PROMPT_ARRAY_SIZE = "Enter number of array:";
    public static final String PROMPT_SEARCH_VALUE = "Enter search value:";
    public static final String ERROR_EMPTY_INPUT = "Input cannot be empty.";
    public static final String ERROR_INVALID_INTEGER = "Please enter a valid integer.";
    public static final String ERROR_OUT_OF_RANGE = "Number must be between 1 and 1000.";
    public static final String LABEL_ARRAY = "The array: ";
    public static final String RESULT_FOUND_PREFIX = "Found ";
    public static final String RESULT_FOUND_AT_INDEX = " at index: ";
    public static final String RESULT_NOT_FOUND = "Search value was not found in the array.";

    /**
     * Prevent instantiation of message utility class.
     */
    private Message() {
    }
}
