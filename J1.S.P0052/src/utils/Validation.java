package utils;

import constants.Constants;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;

public final class Validation {

    /**
     * Ngan khoi tao doi tuong cua lop tien ich kiem tra du lieu.
     */
    private Validation() {
        // Constructor lop tien ich duoc de trong co chu dich.
    }

    /**
     * Kiem tra chuoi dau vao khong rong va tra ve chuoi da cat khoang trang.
     */
    public static String parseNonEmptyString(String rawInput)
            throws InvalidInputException {
        String trimmedInput = "";

        // Tu choi chuoi bi null hoac chi chua khoang trang.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY);
        }

        trimmedInput = rawInput.trim();
        return trimmedInput;
    }

    /**
     * Chuyen doi chuoi sang so nguyen nam trong khoang [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Dam bao chuoi dau vao khong rong truoc khi chuyen sang so.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen chuoi da cat khoang trang thanh so nguyen.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Kiem tra so nguyen co nam trong pham vi cho phep hay khong.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_MENU_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Chuyen doi chuoi sang so thuc huu han lon hon 0 cho dien tich quoc gia.
     */
    public static double parsePositiveDouble(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedValue = 0.0;

        // Dam bao chuoi dau vao khong rong truoc khi chuyen sang so.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen chuoi da cat khoang trang thanh so thuc.
        try {
            parsedValue = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Tu choi cac gia tri khong huu han nhu NaN hoac Infinity.
        if (Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Kiem tra gia tri dien tich phai lon hon 0.
        if (parsedValue <= Constants.MIN_TOTAL_AREA) {
            throw new OutOfRangeException(Message.ERROR_POSITIVE_AREA);
        }

        return parsedValue;
    }
}
