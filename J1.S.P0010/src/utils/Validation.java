package utils;

import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;

public final class Validation {

    /**
     * Ngan viec khoi tao doi tuong tu lop tien ich kiem tra du lieu.
     */
    private Validation() {
    }

    /**
     * Chuyen chuoi thanh so nguyen sau khi kiem tra dau vao khong rong.
     */
    public static int parseInt(String rawInput) throws InvalidInputException {
        int parsedNumber = 0;
        String trimmedInput = "";

        // Tu choi chuoi null hoac rong truoc khi chuyen doi.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Chuyen chuoi da cat khoang trang sang so nguyen va boc loi dinh dang.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INVALID_INTEGER);
        }

        return parsedNumber;
    }

    /**
     * Chuyen chuoi thanh so nguyen va kiem tra nam trong [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        int parsedNumber = 0;

        // Chuyen doi so nguyen bang phuong thuc co ban.
        parsedNumber = Validation.parseInt(rawInput);

        // Kiem tra gioi han duoi va gioi han tren.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_OUT_OF_RANGE);
        }

        return parsedNumber;
    }
}
