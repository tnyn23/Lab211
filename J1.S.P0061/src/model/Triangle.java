package model;

import constants.Constants;
import constants.Message;

public class Triangle extends Shape {

    private double sideA;
    private double sideB;
    private double sideC;

    /**
     * Khoi tao hinh tam giac voi do dai ba canh duoc truyen vao.
     */
    public Triangle(double newSideA, double newSideB, double newSideC) {
        // Khoi tao do dai ba canh cua tam giac.
        this.sideA = newSideA;
        this.sideB = newSideB;
        this.sideC = newSideC;
    }

    /**
     * Tra ve do dai canh A.
     */
    public double getSideA() {
        // Tra ve do dai canh A hien tai.
        return this.sideA;
    }

    /**
     * Cap nhat do dai canh A.
     */
    public void setSideA(double newSideA) {
        // Gan do dai canh A moi.
        this.sideA = newSideA;
    }

    /**
     * Tra ve do dai canh B.
     */
    public double getSideB() {
        // Tra ve do dai canh B hien tai.
        return this.sideB;
    }

    /**
     * Cap nhat do dai canh B.
     */
    public void setSideB(double newSideB) {
        // Gan do dai canh B moi.
        this.sideB = newSideB;
    }

    /**
     * Tra ve do dai canh C.
     */
    public double getSideC() {
        // Tra ve do dai canh C hien tai.
        return this.sideC;
    }

    /**
     * Cap nhat do dai canh C.
     */
    public void setSideC(double newSideC) {
        // Gan do dai canh C moi.
        this.sideC = newSideC;
    }

    /**
     * Tinh chu vi cua hinh tam giac.
     */
    @Override
    public double getPerimeter() {
        double perimeterValue = 0.0;

        // Tinh chu vi tam giac bang tong do dai ba canh.
        perimeterValue = (this.sideA + this.sideB) + this.sideC;
        return perimeterValue;
    }

    /**
     * Tinh dien tich hinh tam giac bang cong thuc Heron.
     */
    @Override
    public double getArea() {
        double halfPerimeter = 0.0;
        double areaSquared = 0.0;
        double areaValue = 0.0;

        // Tinh nua chu vi va ap dung cong thuc tinh dien tich Heron.
        halfPerimeter = this.getPerimeter() / Constants.TRIANGLE_HALF_DIVISOR;
        areaSquared = ((halfPerimeter * (halfPerimeter - this.sideA))
                * (halfPerimeter - this.sideB))
                * (halfPerimeter - this.sideC);
        areaValue = Math.sqrt(areaSquared);
        return areaValue;
    }

    /**
     * Tra ve ten hien thi cua hinh tam giac.
     */
    @Override
    public String getShapeName() {
        // Tra ve hang so ten hinh tam giac.
        return Constants.SHAPE_TRIANGLE;
    }

    /**
     * Tao khoi chuoi chi tiet da dinh dang cho hinh tam giac.
     */
    @Override
    public String buildDetails() {
        StringBuilder detailsBuilder = new StringBuilder();

        // Noi tieu de, ba canh, dien tich va chu vi cua hinh tam giac.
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
