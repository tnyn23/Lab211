package model;

import constants.Constants;
import java.util.Locale;

public abstract class Shape {

    /**
     * Calculates and returns the perimeter of the shape.
     */
    public abstract double getPerimeter();

    /**
     * Calculates and returns the area of the shape.
     */
    public abstract double getArea();

    /**
     * Returns the display name of the shape.
     */
    public abstract String getShapeName();

    /**
     * Builds a formatted summary of the shape's dimensions, area, and perimeter.
     */
    public abstract String buildDetails();

    /**
     * Formats a numeric measurement using a fixed two-decimal US locale pattern.
     */
    protected String formatMetric(double numericValue) {
        String formattedText = "";

        // Format numeric measurement consistently across system locales.
        formattedText = String.format(Locale.US, Constants.DOUBLE_FORMAT, numericValue);
        return formattedText;
    }
}
