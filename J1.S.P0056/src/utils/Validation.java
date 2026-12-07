package utils;

import constants.Constants;
import constants.Message;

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

    // Dung chung cho kiem tra lua chon menu va do tuoi trong doan [min, max]
    public static int getInt(String input, int min, int max) throws Exception {
        String trimmed = Validation.getString(input);
        int value = 0;

        // Parse so nguyen va kiem tra nam trong khoang [min, max]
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

    // Kiem tra so thuc duong lon hon 0 cho muc luong
    public static double getPositiveDouble(String input) throws Exception {
        String trimmed = Validation.getString(input);
        double number = 0.0;

        // Parse so thuc va kiem tra lon hon 0
        try {
            number = Double.parseDouble(trimmed);

            // Bao loi neu la so am, bang 0 hoac khong hop le
            if (Double.isNaN(number)
                    || Double.isInfinite(number)
                    || (number <= Constants.MIN_SALARY)) {
                throw new Exception(Message.POSITIVE_NUMBER);
            }

            return number;
        } catch (NumberFormatException e) {
            // Bao loi khi nhap sai dinh dang so thuc
            throw new Exception(Message.INVALID_NUMBER);
        }
    }
}
