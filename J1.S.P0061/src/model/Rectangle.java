package model;

import constants.Constants;
import constants.Message;

public class Rectangle extends Shape {

    private double width;
    private double length;

    /**
     * Constructs a Rectangle with the specified width and length.
     */
    public Rectangle(double newWidth, double newLength) {
        // Initialize rectangle width and length dimensions.
        this.width = newWidth;
        this.length = newLength;
    }

    /**
     * Returns the width of the rectangle.
     */
    public double getWidth() {
        // Return current rectangle width.
        return this.width;
    }

    /**
     * Updates the width of the rectangle.
     */
    public void setWidth(double newWidth) {
        // Assign new rectangle width.
        this.width = newWidth;
    }

    /**
     * Returns the length of the rectangle.
     */
    public double getLength() {
        // Return current rectangle length.
        return this.length;
    }

    /**
     * Updates the length of the rectangle.
     */
    public void setLength(double newLength) {
        // Assign new rectangle length.
        this.length = newLength;
    }

    /**
     * Calculates the perimeter of the rectangle.
     */
    @Override
    public double getPerimeter() {
        double perimeterValue = 0.0;

        // Compute rectangle perimeter as 2 * (width + length).
        perimeterValue = Constants.RECTANGLE_PERIMETER_MULTIPLIER * (this.width + this.length);
        return perimeterValue;
    }

    /**
     * Calculates the area of the rectangle.
     */
    @Override
    public double getArea() {
        double areaValue = 0.0;

        // Compute rectangle area as width * length.
        areaValue = this.width * this.length;
        return areaValue;
    }

    /**
     * Returns the display name for Rectangle.
     */
    @Override
    public String getShapeName() {
        // Return constant rectangle shape name.
        return Constants.SHAPE_RECTANGLE;
    }

    /**
     * Builds the formatted details block for the rectangle.
     */
    @Override
    public String buildDetails() {
        StringBuilder detailsBuilder = new StringBuilder();

        // Append rectangle header, dimensions, area, and perimeter lines.
        detailsBuilder.append(Message.HEADER_PREFIX);
        detailsBuilder.append(this.getShapeName());
        detailsBuilder.append(Message.HEADER_SUFFIX);
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_WIDTH);
        detailsBuilder.append(this.formatMetric(this.width));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_LENGTH);
        detailsBuilder.append(this.formatMetric(this.length));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_AREA);
        detailsBuilder.append(this.formatMetric(this.getArea()));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_PERIMETER);
        detailsBuilder.append(this.formatMetric(this.getPerimeter()));

        return detailsBuilder.toString();
    }
}
