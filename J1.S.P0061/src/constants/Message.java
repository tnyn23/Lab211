package constants;

public final class Message {

    public static final String PROGRAM_HEADER = "=====Calculator Shape Program=====";

    public static final String PROMPT_RECTANGLE_WIDTH = "Please input side width of Rectangle: ";
    public static final String PROMPT_RECTANGLE_LENGTH = "Please input length of Rectangle: ";
    public static final String PROMPT_CIRCLE_RADIUS = "Please input radius of Circle: ";
    public static final String PROMPT_TRIANGLE_SIDE_A = "Please input side A of Triangle: ";
    public static final String PROMPT_TRIANGLE_SIDE_B = "Please input side B of Triangle: ";
    public static final String PROMPT_TRIANGLE_SIDE_C = "Please input side C of Triangle: ";

    public static final String ERROR_EMPTY = "Input cannot be empty. Please try again.";
    public static final String ERROR_NUMBER = "Input must be a valid number. Please try again.";
    public static final String ERROR_POSITIVE = "Value must be greater than 0. Please try again.";
    public static final String ERROR_INVALID_TRIANGLE =
            "Invalid triangle: sum of any two sides must exceed the third side.";
    public static final String ERROR_NULL_REQUEST = "Shape input data cannot be null.";

    public static final String INFO_NO_SHAPES = "No shapes available to display.";
    public static final String STATUS_CALCULATION_SUCCESS =
            "Shape calculation completed successfully.";

    public static final String HEADER_PREFIX = "-----";
    public static final String HEADER_SUFFIX = "-----";
    public static final String LABEL_WIDTH = "Width: ";
    public static final String LABEL_LENGTH = "Length: ";
    public static final String LABEL_RADIUS = "Radius: ";
    public static final String LABEL_SIDE_A = "Side A: ";
    public static final String LABEL_SIDE_B = "Side B: ";
    public static final String LABEL_SIDE_C = "Side C: ";
    public static final String LABEL_AREA = "Area: ";
    public static final String LABEL_PERIMETER = "Perimeter: ";

    /**
     * Prevents instantiation of the message utility class.
     */
    private Message() {
        // Utility class constructor intentionally left empty.
    }
}
