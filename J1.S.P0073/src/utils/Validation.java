package utils;

import constants.Constants;
import constants.Message;
import exception.DateFormatException;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class Validation {

    /**
     * Ngan khoi tao doi tuong cua lop tien ich kiem tra du lieu.
     */
    private Validation() {
        // Khong cho phep khoi tao lop tien ich.
    }

    /**
     * Kiem tra chuoi dau vao khong null hoac rong va tra ve chuoi da cat khoang trang.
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
     * Chuyen chuoi sang so nguyen va kiem tra nam trong [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Dam bao chuoi dau vao khong rong truoc khi chuyen sang so nguyen.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen chuoi thanh gia tri so nguyen.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Kiem tra gioi han duoi va tren bao gom hai dau mut.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Chuyen chuoi sang so thuc huu han lon hon 0.
     */
    public static double parsePositiveDouble(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedValue = 0.0;

        // Dam bao chuoi dau vao khong rong truoc khi chuyen sang so.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen chuoi thanh gia tri so thuc.
        try {
            parsedValue = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Tu choi cac gia tri NaN hoac vo cuc.
        if (Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Tu choi so tien bang 0 hoac am.
        if (parsedValue <= Constants.MIN_AMOUNT) {
            throw new OutOfRangeException(Message.ERROR_AMOUNT_POSITIVE);
        }

        return parsedValue;
    }

    /**
     * Phan tich ngay lich nghiem ngat theo mau dd-MM-uuuu.
     */
    public static LocalDate parseStrictDate(String rawInput)
            throws InvalidInputException, DateFormatException {
        String trimmedInput = "";
        DateTimeFormatter strictFormatter = DateTimeFormatter
                .ofPattern(Constants.DATE_PARSE_PATTERN)
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate parsedDate = null;

        // Dam bao chuoi dau vao khong rong truoc khi phan tich ngay.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Phan tich ngay nghiem ngat de loai bo ngay khong ton tai nhu 30-02-2026.
        try {
            parsedDate = LocalDate.parse(trimmedInput, strictFormatter);
        } catch (DateTimeParseException ex) {
            throw new DateFormatException(Message.ERROR_DATE);
        }

        return parsedDate;
    }

    /**
     * Dinh dang LocalDate theo mau hien thi chuan dd-MM-yyyy.
     */
    public static String formatDate(LocalDate targetDate) {
        DateTimeFormatter displayFormatter =
                DateTimeFormatter.ofPattern(Constants.DATE_DISPLAY_PATTERN);
        String formattedDate = "";

        // Dinh dang ngay khi tham so khac null.
        if (targetDate != null) {
            formattedDate = targetDate.format(displayFormatter);
        }

        return formattedDate;
    }
}
