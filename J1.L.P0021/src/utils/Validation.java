package utils;

import constants.Constants;
import constants.CourseType;
import constants.Message;
import java.util.Locale;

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

    // Kiem tra ten mon hoc hop le (Java, .Net, C/C++) va chuyen sang CourseType
    public static CourseType getCourse(String input) throws Exception {
        String trimmed = Validation.getString(input);

        // Anh xa chuoi mon hoc khong phan biet hoa thuong sang enum CourseType
        if (Constants.COURSE_JAVA.equalsIgnoreCase(trimmed)) {
            return CourseType.JAVA;
        }

        // Kiem tra mon .Net
        if (Constants.COURSE_DOT_NET.equalsIgnoreCase(trimmed)) {
            return CourseType.DOT_NET;
        }

        // Chap nhan ca C/C++ va cach go tat C++
        if (Constants.COURSE_CPP.equalsIgnoreCase(trimmed)
                || Constants.COURSE_CPP_ALIAS.equalsIgnoreCase(trimmed)) {
            return CourseType.C_CPP;
        }

        throw new Exception(Message.INVALID_COURSE);
    }

    // Dung chung cho kiem tra lua chon 2 ky tu nhu Y/N hoac U/D
    public static String getTwoOption(
            String input,
            String firstOption,
            String secondOption,
            String errorMessage
    ) throws Exception {
        String trimmed = Validation.getString(input);

        // Chap nhan khi khop 1 trong 2 lua chon khong phan biet hoa thuong
        if (trimmed.equalsIgnoreCase(firstOption)
                || trimmed.equalsIgnoreCase(secondOption)) {
            return trimmed.toUpperCase(Locale.ROOT);
        }

        throw new Exception(errorMessage);
    }
}
