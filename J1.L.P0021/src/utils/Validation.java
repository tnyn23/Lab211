package utils;

import constants.Constants;
import constants.CourseName;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;

public final class Validation {

    /**
     * Ngan khoi tao lop tien ich kiem tra du lieu.
     */
    private Validation() {
        // Giu constructor private cho lop tien ich.
    }

    /**
     * Phan tich chuoi thanh so nguyen va kiem tra mien gia tri dong.
     */
    public static int parseIntegerInRange(
            String rawInput,
            int minValue,
            int maxValue,
            String rangeErrorMessage) throws InvalidInputException, OutOfRangeException {
        String trimmedInput = "";
        int parsedValue = 0;

        // Tu choi chuoi dau vao null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Chuyen chuoi so thanh gia tri so nguyen.
        try {
            parsedValue = Integer.parseInt(trimmedInput);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(Message.ERROR_INVALID_INTEGER);
        }

        // Kiem tra can duoi va can tren bao gom hai dau mut.
        if ((parsedValue < minValue) || (parsedValue > maxValue)) {
            throw new OutOfRangeException(rangeErrorMessage);
        }

        return parsedValue;
    }

    /**
     * Kiem tra va chuan hoa ma sinh vien.
     */
    public static String validateStudentId(String rawInput) throws InvalidInputException {
        String trimmedInput = "";

        // Tu choi ma sinh vien null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Kiem tra ma sinh vien dung do dai va tap ky tu cho phep.
        if (!trimmedInput.matches(Constants.STUDENT_ID_REGEX)) {
            throw new InvalidInputException(Message.ERROR_INVALID_ID);
        }

        return trimmedInput;
    }

    /**
     * Kiem tra va chuan hoa ho ten sinh vien.
     */
    public static String validateStudentName(String rawInput) throws InvalidInputException {
        String normalizedInput = "";

        // Tu choi ten sinh vien null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        normalizedInput = rawInput.trim().replaceAll("\\s+", " ");

        // Kiem tra ten da chuan hoa khop mau ho ten chu cai.
        if (!normalizedInput.matches(Constants.STUDENT_NAME_REGEX)) {
            throw new InvalidInputException(Message.ERROR_INVALID_NAME);
        }

        return normalizedInput;
    }

    /**
     * Kiem tra va chuan hoa ma hoc ky.
     */
    public static String validateSemester(String rawInput) throws InvalidInputException {
        String trimmedInput = "";

        // Tu choi hoc ky null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Kiem tra hoc ky khop quy tac do dai va ky tu chu-so.
        if (!trimmedInput.matches(Constants.SEMESTER_REGEX)) {
            throw new InvalidInputException(Message.ERROR_INVALID_SEMESTER);
        }

        return trimmedInput;
    }

    /**
     * Kiem tra hoc ky tuy chon, tra ve chuoi rong neu bo trong.
     */
    public static String validateOptionalSemester(
            String rawInput) throws InvalidInputException {
        // Cho phep de trong de tu dong chon khi sinh vien chi co 1 ban ghi.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            return "";
        }

        return Validation.validateSemester(rawInput);
    }

    /**
     * Phan tich lua chon khoa hoc (1-3) sang enum CourseName tuong ung.
     */
    public static CourseName validateCourseChoice(
            String rawInput) throws InvalidInputException, OutOfRangeException {
        int courseChoice = 0;
        CourseName resolvedCourse = null;

        // Phan tich so nguyen trong mien lua chon khoa hoc hop le.
        courseChoice = Validation.parseIntegerInRange(
                rawInput,
                Constants.MIN_COURSE_CHOICE,
                Constants.MAX_COURSE_CHOICE,
                Message.ERROR_COURSE_RANGE);

        resolvedCourse = CourseName.fromChoice(courseChoice);

        // Phong truong hop gia tri lua chon khong anh xa duoc.
        if (resolvedCourse == null) {
            throw new OutOfRangeException(Message.ERROR_COURSE_RANGE);
        }

        return resolvedCourse;
    }

    /**
     * Phan tich lua chon khoa hoc tuy chon, tra ve null neu bo trong.
     */
    public static CourseName validateOptionalCourseChoice(
            String rawInput) throws InvalidInputException, OutOfRangeException {
        // Cho phep de trong de tu dong chon khi sinh vien chi co 1 ban ghi.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            return null;
        }

        return Validation.validateCourseChoice(rawInput);
    }

    /**
     * Kiem tra lua chon thao tac Cap nhat (U) hoac Xoa (D).
     */
    public static String validateActionChoice(String rawInput) throws InvalidInputException {
        String normalizedInput = "";

        // Tu choi lua chon thao tac null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        normalizedInput = rawInput.trim().toUpperCase();

        // Chi chap nhan ma thao tac U hoac D.
        if (!normalizedInput.equals(Constants.ACTION_UPDATE)
                && !normalizedInput.equals(Constants.ACTION_DELETE)) {
            throw new InvalidInputException(Message.ERROR_INVALID_ACTION);
        }

        return normalizedInput;
    }

    /**
     * Kiem tra lua chon xac nhan Co (Y) hoac Khong (N).
     */
    public static String validateYesNoChoice(String rawInput) throws InvalidInputException {
        String normalizedInput = "";

        // Tu choi dau vao xac nhan null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        normalizedInput = rawInput.trim().toUpperCase();

        // Chi chap nhan ma xac nhan Y hoac N.
        if (!normalizedInput.equals(Constants.CHOICE_YES)
                && !normalizedInput.equals(Constants.CHOICE_NO)) {
            throw new InvalidInputException(Message.ERROR_INVALID_YES_NO);
        }

        return normalizedInput;
    }
}
