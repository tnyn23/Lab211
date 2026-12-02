package model;

import constants.Constants;
import constants.Message;

public class Rectangle extends Shape {

    private double width;
    private double length;

    /**
     * Khoi tao hinh chu nhat voi chieu rong va chieu dai duoc truyen vao.
     */
    public Rectangle(double newWidth, double newLength) {
        // Khoi tao kich thuoc chieu rong va chieu dai hinh chu nhat.
        this.width = newWidth;
        this.length = newLength;
    }

    /**
     * Tra ve chieu rong cua hinh chu nhat.
     */
    public double getWidth() {
        // Tra ve chieu rong hien tai cua hinh chu nhat.
        return this.width;
    }

    /**
     * Cap nhat chieu rong cua hinh chu nhat.
     */
    public void setWidth(double newWidth) {
        // Gan chieu rong moi cho hinh chu nhat.
        this.width = newWidth;
    }

    /**
     * Tra ve chieu dai cua hinh chu nhat.
     */
    public double getLength() {
        // Tra ve chieu dai hien tai cua hinh chu nhat.
        return this.length;
    }

    /**
     * Cap nhat chieu dai cua hinh chu nhat.
     */
    public void setLength(double newLength) {
        // Gan chieu dai moi cho hinh chu nhat.
        this.length = newLength;
    }

    /**
     * Tinh chu vi cua hinh chu nhat.
     */
    @Override
    public double getPerimeter() {
        double perimeterValue = 0.0;

        // Tinh chu vi hinh chu nhat theo cong thuc 2 * (width + length).
        perimeterValue = Constants.RECTANGLE_PERIMETER_MULTIPLIER * (this.width + this.length);
        return perimeterValue;
    }

    /**
     * Tinh dien tich cua hinh chu nhat.
     */
    @Override
    public double getArea() {
        double areaValue = 0.0;

        // Tinh dien tich hinh chu nhat theo cong thuc width * length.
        areaValue = this.width * this.length;
        return areaValue;
    }

    /**
     * Tra ve ten hien thi cua hinh chu nhat.
     */
    @Override
    public String getShapeName() {
        // Tra ve hang so ten hinh chu nhat.
        return Constants.SHAPE_RECTANGLE;
    }

    /**
     * Tao khoi chuoi chi tiet da dinh dang cho hinh chu nhat.
     */
    @Override
    public String buildDetails() {
        StringBuilder detailsBuilder = new StringBuilder();

        // Noi tieu de, kich thuoc, dien tich va chu vi hinh chu nhat.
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
