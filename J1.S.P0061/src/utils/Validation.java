package utils;

import constants.Constants;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;

public final class Validation {

    /**
     * Ngan viec khoi tao doi tuong tu lop tien ich kiem tra du lieu.
     */
    private Validation() {
        // Constructor rong co chu dich cho lop tien ich.
    }

    /**
     * Kiem tra chuoi khong rong va tra ve chuoi da cat khoang trang.
     */
    public static String parseNonEmptyString(String rawInput)
            throws InvalidInputException {
        String trimmedInput = "";

        // Tu choi chuoi null hoac chi chua khoang trang.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY);
        }

        trimmedInput = rawInput.trim();
        return trimmedInput;
    }

    /**
     * Chuyen chuoi thanh so thuc huu han lon hon 0.
     */
    public static double parsePositiveDouble(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedValue = 0.0;

        // Dam bao chuoi dau vao khong rong truoc khi chuyen doi so.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen doi chuoi so sang gia tri double.
        try {
            parsedValue = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_NUMBER);
        }

        // Tu choi cac gia tri khong huu han nhu NaN hoac Infinity.
        if (Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
            throw new InvalidInputException(Message.ERROR_NUMBER);
        }

        // Kiem tra kich thuoc phai lon hon 0.
        if (parsedValue <= Constants.MIN_POSITIVE_VALUE) {
            throw new OutOfRangeException(Message.ERROR_POSITIVE);
        }

        return parsedValue;
    }

    /**
     * Kiem tra ba do dai co duong va thoa man bat dang thuc tam giac khong.
     */
    public static boolean isValidTriangle(
            double firstSide,
            double secondSide,
            double thirdSide) {
        boolean isPositive = false;
        boolean satisfiesInequality = false;

        // Xac nhan ca ba canh deu lon hon 0.
        isPositive = (firstSide > Constants.MIN_POSITIVE_VALUE)
                && (secondSide > Constants.MIN_POSITIVE_VALUE)
                && (thirdSide > Constants.MIN_POSITIVE_VALUE);

        // Xac nhan tong hai canh bat ky lon hon canh con lai.
        satisfiesInequality = ((firstSide + secondSide) > thirdSide)
                && ((firstSide + thirdSide) > secondSide)
                && ((secondSide + thirdSide) > firstSide);

        return (isPositive && satisfiesInequality);
    }
}
