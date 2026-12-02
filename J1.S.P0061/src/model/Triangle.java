package model;

import constants.Constants;
import constants.Message;

public class Triangle extends Shape {

    private double sideA;
    private double sideB;
    private double sideC;

    /**
     * Constructs a Triangle with the specified three side lengths.
     */
    public Triangle(double newSideA, double newSideB, double newSideC) {
        // Initialize all three triangle sides.
        this.sideA = newSideA;
        this.sideB = newSideB;
        this.sideC = newSideC;
    }

    /**
     * Returns the length of side A.
     */
    public double getSideA() {
        // Return current side A length.
        return this.sideA;
    }

    /**
     * Updates the length of side A.
     */
    public void setSideA(double newSideA) {
        // Assign new side A length.
        this.sideA = newSideA;
    }

    /**
     * Returns the length of side B.
     */
    public double getSideB() {
        // Return current side B length.
        return this.sideB;
    }

    /**
     * Updates the length of side B.
     */
    public void setSideB(double newSideB) {
        // Assign new side B length.
        this.sideB = newSideB;
    }

    /**
     * Returns the length of side C.
     */
    public double getSideC() {
        // Return current side C length.
        return this.sideC;
    }

    /**
     * Updates the length of side C.
     */
    public void setSideC(double newSideC) {
        // Assign new side C length.
        this.sideC = newSideC;
    }

    /**
     * Calculates the perimeter of the triangle.
     */
    @Override
    public double getPerimeter() {
        double perimeterValue = 0.0;

        // Compute triangle perimeter as the sum of all three sides.
        perimeterValue = (this.sideA + this.sideB) + this.sideC;
        return perimeterValue;
    }

    /**
     * Calculates the area of the triangle using Heron's formula.
     */
    @Override
    public double getArea() {
        double halfPerimeter = 0.0;
        double areaSquared = 0.0;
        double areaValue = 0.0;

        // Compute semi-perimeter and apply Heron's area formula.
        halfPerimeter = this.getPerimeter() / Constants.TRIANGLE_HALF_DIVISOR;
        areaSquared = ((halfPerimeter * (halfPerimeter - this.sideA))
                * (halfPerimeter - this.sideB))
                * (halfPerimeter - this.sideC);
        areaValue = Math.sqrt(areaSquared);
        return areaValue;
    }

    /**
     * Returns the display name for Triangle.
     */
    @Override
    public String getShapeName() {
        // Return constant triangle shape name.
        return Constants.SHAPE_TRIANGLE;
    }

    /**
     * Builds the formatted details block for the triangle.
     */
    @Override
    public String buildDetails() {
        StringBuilder detailsBuilder = new StringBuilder();

        // Append triangle header, sides, area, and perimeter lines.
        detailsBuilder.append(Message.HEADER_PREFIX);
        detailsBuilder.append(this.getShapeName());
        detailsBuilder.append(Message.HEADER_SUFFIX);
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_SIDE_A);
        detailsBuilder.append(this.formatMetric(this.sideA));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_SIDE_B);
        detailsBuilder.append(this.formatMetric(this.sideB));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_SIDE_C);
        detailsBuilder.append(this.formatMetric(this.sideC));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_AREA);
        detailsBuilder.append(this.formatMetric(this.getArea()));
        detailsBuilder.append("\n");
        detailsBuilder.append(Message.LABEL_PERIMETER);
        detailsBuilder.append(this.formatMetric(this.getPerimeter()));

        return detailsBuilder.toString();
    }
}
