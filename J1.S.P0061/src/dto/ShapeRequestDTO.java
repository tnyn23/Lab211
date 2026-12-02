package dto;

public class ShapeRequestDTO {

    private double rectangleWidth;
    private double rectangleLength;
    private double circleRadius;
    private double triangleSideA;
    private double triangleSideB;
    private double triangleSideC;

    /**
     * Khoi tao ShapeRequestDTO rong voi cac kich thuoc bang 0.
     */
    public ShapeRequestDTO() {
        // Khoi tao tat ca cac truong kich thuoc bang 0.
        this.rectangleWidth = 0.0;
        this.rectangleLength = 0.0;
        this.circleRadius = 0.0;
        this.triangleSideA = 0.0;
        this.triangleSideB = 0.0;
        this.triangleSideC = 0.0;
    }

    /**
     * Khoi tao ShapeRequestDTO voi day du kich thuoc cac hinh.
     */
    public ShapeRequestDTO(
            double newRectangleWidth,
            double newRectangleLength,
            double newCircleRadius,
            double newTriangleSideA,
            double newTriangleSideB,
            double newTriangleSideC) {
        // Luu tat ca kich thuoc truyen tu tang giao dien nguoi dung.
        this.rectangleWidth = newRectangleWidth;
        this.rectangleLength = newRectangleLength;
        this.circleRadius = newCircleRadius;
        this.triangleSideA = newTriangleSideA;
        this.triangleSideB = newTriangleSideB;
        this.triangleSideC = newTriangleSideC;
    }

    /**
     * Tra ve chieu rong hinh chu nhat.
     */
    public double getRectangleWidth() {
        // Tra ve chieu rong hinh chu nhat da luu.
        return this.rectangleWidth;
    }

    /**
     * Cap nhat chieu rong hinh chu nhat.
     */
    public void setRectangleWidth(double newRectangleWidth) {
        // Gan gia tri chieu rong hinh chu nhat.
        this.rectangleWidth = newRectangleWidth;
    }

    /**
     * Tra ve chieu dai hinh chu nhat.
     */
    public double getRectangleLength() {
        // Tra ve chieu dai hinh chu nhat da luu.
        return this.rectangleLength;
    }

    /**
     * Cap nhat chieu dai hinh chu nhat.
     */
    public void setRectangleLength(double newRectangleLength) {
        // Gan gia tri chieu dai hinh chu nhat.
        this.rectangleLength = newRectangleLength;
    }

    /**
     * Tra ve ban kinh hinh tron.
     */
    public double getCircleRadius() {
        // Tra ve ban kinh hinh tron da luu.
        return this.circleRadius;
    }

    /**
     * Cap nhat ban kinh hinh tron.
     */
    public void setCircleRadius(double newCircleRadius) {
        // Gan gia tri ban kinh hinh tron.
        this.circleRadius = newCircleRadius;
    }

    /**
     * Tra ve canh A cua hinh tam giac.
     */
    public double getTriangleSideA() {
        // Tra ve do dai canh A da luu.
        return this.triangleSideA;
    }

    /**
     * Cap nhat canh A cua hinh tam giac.
     */
    public void setTriangleSideA(double newTriangleSideA) {
        // Gan gia tri canh A cua tam giac.
        this.triangleSideA = newTriangleSideA;
    }

    /**
     * Tra ve canh B cua hinh tam giac.
     */
    public double getTriangleSideB() {
        // Tra ve do dai canh B da luu.
        return this.triangleSideB;
    }

    /**
     * Cap nhat canh B cua hinh tam giac.
     */
    public void setTriangleSideB(double newTriangleSideB) {
        // Gan gia tri canh B cua tam giac.
        this.triangleSideB = newTriangleSideB;
    }

    /**
     * Tra ve canh C cua hinh tam giac.
     */
    public double getTriangleSideC() {
        // Tra ve do dai canh C da luu.
        return this.triangleSideC;
    }

    /**
     * Cap nhat canh C cua hinh tam giac.
     */
    public void setTriangleSideC(double newTriangleSideC) {
        // Gan gia tri canh C cua tam giac.
        this.triangleSideC = newTriangleSideC;
    }
}
