package dto;

public class ShapeResponseDTO {

    private String shapeName;
    private double area;
    private double perimeter;
    private String details;

    /**
     * Constructs a ShapeResponseDTO with computed shape output fields.
     */
    public ShapeResponseDTO(
            String newShapeName,
            double newArea,
            double newPerimeter,
            String newDetails) {
        // Store computed shape attributes for view presentation.
        this.shapeName = newShapeName;
        this.area = newArea;
        this.perimeter = newPerimeter;
        this.details = newDetails;
    }

    /**
     * Returns the name of the shape.
     */
    public String getShapeName() {
        // Return stored shape name.
        return this.shapeName;
    }

    /**
     * Updates the name of the shape.
     */
    public void setShapeName(String newShapeName) {
        // Assign new shape name.
        this.shapeName = newShapeName;
    }

    /**
     * Returns the computed area.
     */
    public double getArea() {
        // Return stored area value.
        return this.area;
    }

    /**
     * Updates the computed area.
     */
    public void setArea(double newArea) {
        // Assign new area value.
        this.area = newArea;
    }

    /**
     * Returns the computed perimeter.
     */
    public double getPerimeter() {
        // Return stored perimeter value.
        return this.perimeter;
    }

    /**
     * Updates the computed perimeter.
     */
    public void setPerimeter(double newPerimeter) {
        // Assign new perimeter value.
        this.perimeter = newPerimeter;
    }

    /**
     * Returns the formatted shape details text.
     */
    public String getDetails() {
        // Return formatted details block.
        return this.details;
    }

    /**
     * Updates the formatted shape details text.
     */
    public void setDetails(String newDetails) {
        // Assign formatted details block.
        this.details = newDetails;
    }
}
