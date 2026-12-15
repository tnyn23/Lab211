package utils;

import constants.Constants;
import constants.Message;
import constants.TaskType;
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

    // Kiem tra ma loai cong viec [1, 4] va anh xa sang enum TaskType
    public static TaskType getTaskType(String input) throws Exception {
        int typeId = Validation.getInt(
                input,
                Constants.MIN_TYPE_ID,
                Constants.MAX_TYPE_ID
        );

        // Chuyen ma so sang hang so TaskType tuong ung
        switch (typeId) {
            case Constants.TYPE_CODE_ID:
                return TaskType.CODE;

            case Constants.TYPE_TEST_ID:
                return TaskType.TEST;

            case Constants.TYPE_DESIGN_ID:
                return TaskType.DESIGN;

            case Constants.TYPE_REVIEW_ID:
                return TaskType.REVIEW;

            default:
                return TaskType.CODE;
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

    // Kiem tra gio lam viec nam trong [8.0, 17.5] va chia het cho 0.5
    public static double getPlanTime(String input) throws Exception {
        String trimmed = Validation.getString(input);
        double time = 0.0;

        // Parse so thuc va kiem tra khung gio cung buoc nhay 0.5
        try {
            time = Double.parseDouble(trimmed);

            // Bao loi neu gio nam ngoai [8.0, 17.5] hoac khong chan nua tieng
            if (Double.isNaN(time)
                    || Double.isInfinite(time)
                    || (time < Constants.MIN_TIME)
                    || (time > Constants.MAX_TIME)
                    || (((time * Constants.HALF_HOUR_FACTOR) % 1.0) != 0.0)) {
                throw new Exception(Message.INVALID_TIME);
            }

            return time;
        } catch (NumberFormatException e) {
            // Bao loi khi nhap sai dinh dang so thuc
            throw new Exception(Message.INVALID_NUMBER);
        }
    }
}
