package model;

import constants.Constants;
import java.util.Locale;

public abstract class Shape {

    /**
     * Tinh va tra ve chu vi cua hinh.
     */
    public abstract double getPerimeter();

    /**
     * Tinh va tra ve dien tich cua hinh.
     */
    public abstract double getArea();

    /**
     * Tra ve ten hien thi cua hinh.
     */
    public abstract String getShapeName();

    /**
     * Tao chuoi tom tat dinh dang gom kich thuoc, dien tich va chu vi.
     */
    public abstract String buildDetails();

    /**
     * Dinh dang gia tri so theo mau 2 chu so thap phan chuan Locale.US.
     */
    protected String formatMetric(double numericValue) {
        String formattedText = "";

        // Dinh dang gia tri so nhat quan tren moi cau hinh locale he thong.
        formattedText = String.format(Locale.US, Constants.DOUBLE_FORMAT, numericValue);
        return formattedText;
    }
}
