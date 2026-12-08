package utils;

import constants.Constants;
import constants.Message;

public final class Validation {

    // Ngan khoi tao doi tuong Validation
    private Validation() {
    }

    // Kiem tra chuoi nhap vao la so nguyen hop le
    public static int getInt(String input) throws Exception {
        // Bao loi neu chuoi null hoac de trong
        if ((input == null) || input.trim().isEmpty()) {
            throw new Exception(Message.EMPTY_INPUT);
        }

        // Chuyen doi chuoi sang so nguyen
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            // Bao loi khi nhap ky tu khong phai so nguyen
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

    // Kiem tra kich thuoc mang la so nguyen duong >= 1
    public static int getPositiveSize(String input) throws Exception {
        int size = Validation.getInt(input);

        // Bao loi neu kich thuoc mang nho hon 1
        if (size < Constants.MIN_SIZE) {
            throw new Exception(Message.POSITIVE_SIZE);
        }

        return size;
    }
}
