package utils;

import constants.Message;

public final class Validation {

    // Ngan khoi tao doi tuong Validation
    private Validation() {
    }

    // Kiem tra lua chon menu nam trong doan [min, max]
    public static int getInt(String input, int min, int max) throws Exception {
        int value = 0;

        // Bao loi neu chuoi rong hoac null
        if ((input == null) || input.trim().isEmpty()) {
            throw new Exception(Message.EMPTY_INPUT);
        }

        // Parse so nguyen va kiem tra bien [min, max]
        try {
            value = Integer.parseInt(input.trim());

            // Bao loi neu gia tri nam ngoai khoang menu
            if ((value < min) || (value > max)) {
                throw new Exception(String.format(Message.INVALID_RANGE, min, max));
            }

            return value;
        } catch (NumberFormatException e) {
            // Bao loi khi nhap chu thay vi so nguyen
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

    // Dung chung de kiem tra Account (10 so) va Password (8-31 chu + so)
    public static String getByRegex(
            String input,
            String regex,
            String errorMessage
    ) throws Exception {
        // Bao loi neu chuoi null hoac khong khop bieu thuc chinh quy
        if ((input == null) || !input.trim().matches(regex)) {
            throw new Exception(errorMessage);
        }

        return input.trim();
    }

    // Kiem tra ma Captcha nguoi dung nhap khop voi ma Captcha sinh ra
    public static void checkCaptcha(
            String input,
            String generated,
            String errorMessage
    ) throws Exception {
        // Bao loi neu chuoi nhap rong hoac khong trung khop Captcha
        if ((input == null) || !generated.equals(input.trim())) {
            throw new Exception(errorMessage);
        }
    }
}
