package model;

import constants.Constants;
import constants.Message;

public class Circle extends Shape {

    private double radius;

    /**
     * Khoi tao hinh tron voi ban kinh duoc truyen vao.
     */
    public Circle(double newRadius) {
        // Khoi tao kich thuoc ban kinh hinh tron.
        this.radius = newRadius;
    }

    /**
     * Tra ve ban kinh cua hinh tron.
     */
    public double getRadius() {
        // Tra ve ban kinh hien tai cua hinh tron.
        return this.radius;
    }

    /**
     * Cap nhat ban kinh cua hinh tron.
     */
    public void setRadius(double newRadius) {
        // Gan ban kinh moi cho hinh tron.
        this.radius = newRadius;
    }

    /**
     * Tinh chu vi cua hinh tron.
     */
    @Override
    public double getPerimeter() {
        double perimeterValue = 0.0;

        // Tinh chu vi hinh tron theo cong thuc 2 * PI * radius.
        perimeterValue = (Constants.CIRCLE_PERIMETER_MULTIPLIER * Math.PI) * this.radius;
        return perimeterValue;
    }

    /**
     * Tinh dien tich cua hinh tron.
     */
    @Override
    public double getArea() {
        double areaValue = 0.0;

        // Tinh dien tich hinh tron theo cong thuc PI * radius * radius.
        areaValue = Math.PI * (this.radius * this.radius);
        return areaValue;
    }

    /**
     * Tra ve ten hien thi cua hinh tron.
     */
    @Override
    public String getShapeName() {
        // Tra ve hang so ten hinh tron.
        return Constants.SHAPE_CIRCLE;
    }

    /**
     * Tao khoi chuoi chi tiet da dinh dang cho hinh tron.
     */
    @Override
    public String buildDetails() {
        StringBuilder detailsBuilder = new StringBuilder();

        // Noi tieu de, ban kinh, dien tich va chu vi cua hinh tron.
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
