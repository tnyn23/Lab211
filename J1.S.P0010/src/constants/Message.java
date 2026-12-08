package constants;

public final class Message {

    // Ngan khoi tao doi tuong Message
    private Message() {
    }

    public static final String ENTER_SIZE = "Enter number of array: ";
    public static final String ENTER_SEARCH = "Enter search value: ";

    public static final String ARRAY_PREFIX = "The array: [";
    public static final String ARRAY_SEPARATOR = ", ";
    public static final String ARRAY_SUFFIX = "]";

    public static final String FOUND_FORMAT = "Found %d at index: %d";
    public static final String NOT_FOUND_FORMAT = "Not found %d in array!";

    public static final String EMPTY_INPUT = "Input cannot be empty!";
    public static final String INVALID_NUMBER = "Invalid integer!";
    public static final String POSITIVE_SIZE = "Array size must be >= 1!";
}
