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
     * Chuyen chuoi thanh so nguyen va kiem tra nam trong [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Tu choi chuoi rong truoc khi chuyen doi sang so nguyen.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen doi chuoi da cat khoang trang sang so nguyen.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Kiem tra gioi han duoi va gioi han tren cua gia tri so.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Chuyen doi so nguyen tuy chon (tra ve null neu dau vao rong).
     */
    public static Integer parseOptionalIntInRange(String rawInput, int minValue,
            int maxValue) throws InvalidInputException, OutOfRangeException {
        int parsedNumber = 0;

        // Tra ve null khi nguoi dung bo trong truong cap nhat tuy chon.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            return null;
        }

        // Kiem tra gia tri so khi nguoi dung nhap gia tri thay the.
        parsedNumber = Validation.parseIntInRange(rawInput, minValue, maxValue);
        return Integer.valueOf(parsedNumber);
    }

    /**
     * Chuan hoa khoang trang va viet hoa chu cai dau cua moi tu.
     */
    public static String formatProperText(String rawText) {
        String [] wordArray = rawText.trim().toLowerCase().split("\\s+");
        StringBuilder textBuilder = new StringBuilder();

        // Viet hoa chu cai dau moi tu va ngan cach bang mot dau cach.
        for (int index = 0; index < wordArray.length; index++) {
            textBuilder.append(Character.toUpperCase(wordArray[index].charAt(0)));

            // Noi phan chu thuong con lai neu tu co nhieu hon 1 ky tu.
            if (wordArray[index].length() > 1) {
                textBuilder.append(wordArray[index].substring(1));
            }

            // Chen mot dau cach giua cac tu lien ke.
            if (index < (wordArray.length - 1)) {
                textBuilder.append(" ");
            }
        }

        return textBuilder.toString();
    }
}
