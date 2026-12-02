package dto;

public class ShapeRequestDTO {

    private double rectangleWidth;
    private double rectangleLength;
    private double circleRadius;
    private double triangleSideA;
    private double triangleSideB;
    private double triangleSideC;

    /**
     * Constructs an empty ShapeRequestDTO with zeroed dimensions.
     */
    public ShapeRequestDTO() {
        // Initialize all numeric request fields to zero.
        this.rectangleWidth = 0.0;
        this.rectangleLength = 0.0;
        this.circleRadius = 0.0;
        this.triangleSideA = 0.0;
        this.triangleSideB = 0.0;
        this.triangleSideC = 0.0;
    }

    /**
     * Constructs a ShapeRequestDTO containing all shape dimensions.
     */
    public ShapeRequestDTO(
            double newRectangleWidth,
            double newRectangleLength,
            double newCircleRadius,
            double newTriangleSideA,
            double newTriangleSideB,
            double newTriangleSideC) {
        // Store all dimensions transferred from the user interface layer.
        this.rectangleWidth = newRectangleWidth;
        this.rectangleLength = newRectangleLength;
        this.circleRadius = newCircleRadius;
        this.triangleSideA = newTriangleSideA;
        this.triangleSideB = newTriangleSideB;
        this.triangleSideC = newTriangleSideC;
    }

    /**
     * Returns the rectangle width.
     */
    public double getRectangleWidth() {
        // Return stored rectangle width.
        return this.rectangleWidth;
    }

    /**
     * Updates the rectangle width.
     */
    public void setRectangleWidth(double newRectangleWidth) {
        // Assign rectangle width value.
        this.rectangleWidth = newRectangleWidth;
    }

    /**
     * Returns the rectangle length.
     */
    public double getRectangleLength() {
        // Return stored rectangle length.
        return this.rectangleLength;
    }

    /**
     * Updates the rectangle length.
     */
    public void setRectangleLength(double newRectangleLength) {
        // Assign rectangle length value.
        this.rectangleLength = newRectangleLength;
    }

    /**
     * Returns the circle radius.
     */
    public double getCircleRadius() {
        // Return stored circle radius.
        return this.circleRadius;
    }

    /**
     * Updates the circle radius.
     */
    public void setCircleRadius(double newCircleRadius) {
        // Assign circle radius value.
        this.circleRadius = newCircleRadius;
    }

    /**
     * Returns side A of the triangle.
     */
    public double getTriangleSideA() {
        // Return stored triangle side A.
        return this.triangleSideA;
    }

    /**
     * Updates side A of the triangle.
     */
    public void setTriangleSideA(double newTriangleSideA) {
        // Assign triangle side A value.
        this.triangleSideA = newTriangleSideA;
    }

    /**
     * Returns side B of the triangle.
     */
    public double getTriangleSideB() {
        // Return stored triangle side B.
        return this.triangleSideB;
    }

    /**
     * Updates side B of the triangle.
     */
    public void setTriangleSideB(double newTriangleSideB) {
        // Assign triangle side B value.
        this.triangleSideB = newTriangleSideB;
    }

    /**
     * Returns side C of the triangle.
     */
    public double getTriangleSideC() {
        // Return stored triangle side C.
        return this.triangleSideC;
    }

    /**
     * Updates side C of the triangle.
     */
    public void setTriangleSideC(double newTriangleSideC) {
        // Assign triangle side C value.
        this.triangleSideC = newTriangleSideC;
    }
}
