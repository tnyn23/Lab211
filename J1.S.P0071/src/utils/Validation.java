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
     * Ngan khoi tao lop tien ich kiem tra du lieu.
     */
    private Validation() {
    }

    /**
     * Kiem tra chuoi dau vao khong rong va tra ve chuoi da cat khoang trang.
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
     * Phan tich so nguyen trong doan [minValue, maxValue].
     */
    public static int parseIntInRange(String rawInput, int minValue, int maxValue)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedNumber = 0;

        // Dam bao chuoi khong rong truoc khi phan tich so.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen chuoi thanh gia tri so nguyen.
        try {
            parsedNumber = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INT);
        }

        // Kiem tra can duoi va can tren cua gia tri.
        if ((parsedNumber < minValue) || (parsedNumber > maxValue)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        return parsedNumber;
    }

    /**
     * Phan tich gio cong viec trong [8.0, 17.5] voi buoc nhay 0.5 gio.
     */
    public static double parsePlanTime(String rawInput)
            throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        double parsedTime = 0.0;
        double remainder = 0.0;

        // Dam bao chuoi khong rong truoc khi phan tich so thuc.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Chuyen chuoi da cat khoang trang thanh so thuc double.
        try {
            parsedTime = Double.parseDouble(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_DOUBLE);
        }

        // Kiem tra khoang gia tri [8.0, 17.5].
        if ((parsedTime < Constants.MIN_PLAN_TIME)
                || (parsedTime > Constants.MAX_PLAN_TIME)) {
            throw new OutOfRangeException(Message.ERROR_RANGE);
        }

        // Kiem tra gio co la boi so dung cua 0.5 hay khong.
        remainder = (parsedTime * Constants.TIME_STEP_MULTIPLIER) % 1.0;

        // Tu choi gia tri khong nam tren moc buoc 0.5 gio.
        if (remainder != Constants.ZERO_REMAINDER) {
            throw new InvalidInputException(Message.ERROR_TIME_STEP);
        }

        return parsedTime;
    }

    /**
     * Phan tich nghiem ngat chuoi ngay theo dinh dang dd-MM-yyyy.
     */
    public static LocalDate parseStrictDate(String rawInput)
            throws InvalidInputException, DateFormatException {
        String trimmedInput = "";
        DateTimeFormatter strictFormatter = DateTimeFormatter
                .ofPattern(Constants.DATE_PATTERN)
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate parsedDate = null;

        // Tu choi chuoi ngay trong truoc khi phan tich.
        trimmedInput = Validation.parseNonEmptyString(rawInput);

        // Phan tich ngay nghiem ngat de loai bo ngay khong ton tai nhu 30-02.
        try {
            parsedDate = LocalDate.parse(trimmedInput, strictFormatter);
        } catch (DateTimeParseException ex) {
            throw new DateFormatException(Message.ERROR_DATE);
        }

        return parsedDate;
    }

    /**
     * Chuan hoa khoang trang va viet hoa chu cai dau moi tu.
     */
    public static String formatProperName(String rawName) {
        String [] wordArray = rawName.trim().toLowerCase().split("\\s+");
        StringBuilder nameBuilder = new StringBuilder();

        // Viet hoa tung tu va noi lai bang mot dau cach.
        for (int index = 0; index < wordArray.length; index++) {
            nameBuilder.append(Character.toUpperCase(wordArray[index].charAt(0)));

            // Noi phan chu thuong con lai khi tu co nhieu hon 1 ky tu.
            if (wordArray[index].length() > 1) {
                nameBuilder.append(wordArray[index].substring(1));
            }

            // Chen mot dau cach giua hai tu lien ke.
            if (index < (wordArray.length - 1)) {
                nameBuilder.append(" ");
            }
        }

        return nameBuilder.toString();
    }
}
