package constants;

public final class Constants {

    public static final double MIN_POSITIVE_VALUE = 0.0;
    public static final double RECTANGLE_PERIMETER_MULTIPLIER = 2.0;
    public static final double CIRCLE_PERIMETER_MULTIPLIER = 2.0;
    public static final double TRIANGLE_HALF_DIVISOR = 2.0;
    public static final int TRIANGLE_SIDE_COUNT = 3;

    public static final String SHAPE_RECTANGLE = "Rectangle";
    public static final String SHAPE_CIRCLE = "Circle";
    public static final String SHAPE_TRIANGLE = "Triangle";
    public static final String DOUBLE_FORMAT = "%.2f";

    /**
     * Prevents instantiation of the constants utility class.
     */
    private Constants() {
        // Utility class constructor intentionally left empty.
    }
}
