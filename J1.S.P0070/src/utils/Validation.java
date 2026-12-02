package utils;

import constants.Constants;
import constants.Message;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Locale;
import java.util.ResourceBundle;

public final class Validation {

    /**
     * Ngan khoi tao lop tien ich kiem tra du lieu.
     */
    private Validation() {
        // Giu constructor private cho lop tien ich.
    }

    /**
     * Tai thong bao theo ngon ngu tu ResourceBundle voi locale da cho.
     */
    public static String getLocalizedMessage(Locale targetLocale, String messageKey) {
        Locale effectiveLocale = targetLocale;
        ResourceBundle messageBundle = null;

        // Mac dinh dung tieng Anh neu ben goi khong truyen locale.
        if (effectiveLocale == null) {
            effectiveLocale = Locale.forLanguageTag(Constants.LOCALE_ENGLISH);
        }

        // Nap goi tai nguyen theo locale va lay chuoi thong bao tuong ung.
        messageBundle = ResourceBundle.getBundle(Constants.BUNDLE_BASE_NAME, effectiveLocale);
        return messageBundle.getString(messageKey);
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

        // Tu choi lua chon menu null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            throw new InvalidInputException(Message.ERROR_EMPTY_INPUT);
        }

        trimmedInput = rawInput.trim();

        // Chuyen chuoi thanh gia tri so nguyen.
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
     * Kiem tra so tai khoan gom dung 10 chu so.
     */
    public static String validateAccountNumber(
            String rawInput,
            Locale targetLocale) throws InvalidInputException {
        String trimmedInput = "";
        String errorMessage = "";

        // Tu choi dau vao null hoac trong voi thong bao theo ngon ngu.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_EMPTY);
            throw new InvalidInputException(errorMessage);
        }

        trimmedInput = rawInput.trim();

        // Kiem tra so tai khoan khop mau gom dung 10 chu so.
        if (!trimmedInput.matches(Constants.ACCOUNT_REGEX)) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_ACCOUNT);
            throw new InvalidInputException(errorMessage);
        }

        return trimmedInput;
    }

    /**
     * Kiem tra mat khau dai 8-31 ky tu va co ca chu cai lan chu so.
     */
    public static String validatePassword(
            String rawInput,
            Locale targetLocale) throws InvalidInputException {
        String errorMessage = "";

        // Tu choi mat khau null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_EMPTY);
            throw new InvalidInputException(errorMessage);
        }

        // Kiem tra do dai 8-31 ky tu va gom ca chu cai lan chu so.
        if (!rawInput.matches(Constants.PASSWORD_REGEX)) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_PASSWORD);
            throw new InvalidInputException(errorMessage);
        }

        return rawInput;
    }

    /**
     * Kiem tra ma captcha nguoi dung nhap khop chinh xac voi ma da sinh.
     */
    public static String validateCaptcha(
            String rawInput,
            String expectedCaptcha,
            Locale targetLocale) throws InvalidInputException {
        String trimmedInput = "";
        String errorMessage = "";

        // Tu choi ma captcha null hoac bo trong.
        if ((rawInput == null) || rawInput.trim().isEmpty()) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_EMPTY);
            throw new InvalidInputException(errorMessage);
        }

        trimmedInput = rawInput.trim();

        // Yeu cau khop chinh xac phan biet hoa thuong voi ma captcha da sinh.
        if ((expectedCaptcha == null) || !trimmedInput.equals(expectedCaptcha)) {
            errorMessage = Validation.getLocalizedMessage(targetLocale, Message.KEY_ERROR_CAPTCHA);
            throw new InvalidInputException(errorMessage);
        }

        return trimmedInput;
    }
}
