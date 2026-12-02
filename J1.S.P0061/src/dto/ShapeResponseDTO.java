package dto;

public class ShapeResponseDTO {

    private String shapeName;
    private double area;
    private double perimeter;
    private String details;

    /**
     * Khoi tao ShapeResponseDTO voi cac truong ket qua da tinh toan.
     */
    public ShapeResponseDTO(
            String newShapeName,
            double newArea,
            double newPerimeter,
            String newDetails) {
        // Luu cac thuoc tinh hinh da tinh toan de view hien thi.
        this.shapeName = newShapeName;
        this.area = newArea;
        this.perimeter = newPerimeter;
        this.details = newDetails;
    }

    /**
     * Tra ve ten cua hinh.
     */
    public String getShapeName() {
        // Tra ve ten hinh da luu.
        return this.shapeName;
    }

    /**
     * Cap nhat ten cua hinh.
     */
    public void setShapeName(String newShapeName) {
        // Gan ten hinh moi.
        this.shapeName = newShapeName;
    }

    /**
     * Tra ve dien tich da tinh toan.
     */
    public double getArea() {
        // Tra ve gia tri dien tich da luu.
        return this.area;
    }

    /**
     * Cap nhat dien tich da tinh toan.
     */
    public void setArea(double newArea) {
        // Gan gia tri dien tich moi.
        this.area = newArea;
    }

    /**
     * Tra ve chu vi da tinh toan.
     */
    public double getPerimeter() {
        // Tra ve gia tri chu vi da luu.
        return this.perimeter;
    }

    /**
     * Cap nhat chu vi da tinh toan.
     */
    public void setPerimeter(double newPerimeter) {
        // Gan gia tri chu vi moi.
        this.perimeter = newPerimeter;
    }

    /**
     * Tra ve chuoi chi tiet hinh da dinh dang.
     */
    public String getDetails() {
        // Tra ve khoi thong tin chi tiet da dinh dang.
        return this.details;
    }

    /**
     * Cap nhat chuoi chi tiet hinh da dinh dang.
     */
    public void setDetails(String newDetails) {
        // Gan khoi thong tin chi tiet da dinh dang.
        this.details = newDetails;
    }
}
