package model;

import constants.Constants;
import constants.Message;

public class Circle extends Shape {

    private double radius;

    /**
     * Constructs a Circle with the specified radius.
     */
    public Circle(double newRadius) {
        // Initialize circle radius dimension.
        this.radius = newRadius;
    }

    /**
     * Returns the radius of the circle.
     */
    public double getRadius() {
        // Return current circle radius.
        return this.radius;
    }

    /**
     * Updates the radius of the circle.
     */
    public void setRadius(double newRadius) {
        // Assign new circle radius.
        this.radius = newRadius;
    }

    /**
     * Calculates the circumference (perimeter) of the circle.
     */
    @Override
    public double getPerimeter() {
        double perimeterValue = 0.0;

        // Compute circle perimeter as 2 * PI * radius.
        perimeterValue = (Constants.CIRCLE_PERIMETER_MULTIPLIER * Math.PI) * this.radius;
        return perimeterValue;
    }

    /**
     * Calculates the area of the circle.
     */
    @Override
    public double getArea() {
        double areaValue = 0.0;

        // Compute circle area as PI * radius * radius.
        areaValue = Math.PI * (this.radius * this.radius);
        return areaValue;
    }

    /**
     * Returns the display name for Circle.
     */
    @Override
    public String getShapeName() {
        // Return constant circle shape name.
        return Constants.SHAPE_CIRCLE;
    }

    /**
     * Builds the formatted details block for the circle.
     */
    @Override
    public String buildDetails() {
        StringBuilder detailsBuilder = new StringBuilder();

        // Append circle header, radius, area, and perimeter lines.
        detailsBuilder.append(Message.HEADER_PREFIX);
        detailsBuilder.append(this.getShapeName());
        detailsBuilder.append(Message.HEADER_SUFFIX);
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_RADIUS);
        detailsBuilder.append(this.formatMetric(this.radius));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_AREA);
        detailsBuilder.append(this.formatMetric(this.getArea()));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_PERIMETER);
        detailsBuilder.append(this.formatMetric(this.getPerimeter()));

        return detailsBuilder.toString();
    }
}
