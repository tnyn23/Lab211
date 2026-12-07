package utils;

import constants.Constants;
import constants.Message;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class Validation {

    // Ngan khoi tao doi tuong Validation
    private Validation() {
    }

    // Kiem tra chuoi khong null va khong de trong
    public static String getString(String input) throws Exception {
        // Bao loi neu chuoi null hoac chi co khoang trang
        if ((input == null) || input.trim().isEmpty()) {
            throw new Exception(Message.EMPTY_INPUT);
        }

        return input.trim();
    }

    // Kiem tra so nguyen nam trong khoang [min, max]
    public static int getInt(String input, int min, int max) throws Exception {
        String trimmed = Validation.getString(input);
        int value = 0;

        // Parse so nguyen va kiem tra bien [min, max]
        try {
            value = Integer.parseInt(trimmed);

            // Bao loi neu gia tri nam ngoai bien cho phep
            if ((value < min) || (value > max)) {
                throw new Exception(String.format(Message.INVALID_RANGE, min, max));
            }

            return value;
        } catch (NumberFormatException e) {
            // Bao loi khi nhap chu thay vi so nguyen
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

    // Kiem tra so tien la so thuc duong lon hon 0
    public static double getPositiveDouble(String input) throws Exception {
        String trimmed = Validation.getString(input);
        double number = 0.0;

        // Parse so thuc va kiem tra lon hon 0
        try {
            number = Double.parseDouble(trimmed);

            // Bao loi neu la so am, bang 0 hoac khong hop le
            if (Double.isNaN(number)
                    || Double.isInfinite(number)
                    || (number <= Constants.MIN_AMOUNT)) {
                throw new Exception(Message.POSITIVE_AMOUNT);
            }

            return number;
        } catch (NumberFormatException e) {
            // Bao loi khi nhap sai dinh dang so thuc
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

    // Kiem tra ngay hop le nghiem ngat theo dinh dang dd-MM-yyyy
    public static LocalDate getStrictDate(String input) throws Exception {
        String trimmed = Validation.getString(input);
        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern(Constants.DATE_PARSE_PATTERN)
                .withResolverStyle(ResolverStyle.STRICT);

        // Parse ngay nghiem ngat de chan ngay khong ton tai nhu 30-02
        try {
            return LocalDate.parse(trimmed, formatter);
        } catch (DateTimeParseException e) {
            // Bao loi khi nhap sai dinh dang hoac sai ngay lich
            throw new Exception(Message.INVALID_DATE);
        }
    }
}
