package constants;

public final class Constants {

    public static final int MENU_VIETNAMESE = 1;
    public static final int MENU_ENGLISH = 2;
    public static final int MENU_EXIT = 3;

    public static final int ACCOUNT_LENGTH = 10;
    public static final int PASSWORD_MIN_LENGTH = 8;
    public static final int PASSWORD_MAX_LENGTH = 31;
    public static final int CAPTCHA_LENGTH = 6;

    public static final String ACCOUNT_REGEX = "^\\d{10}$";
    public static final String PASSWORD_REGEX =
            "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,31}$";
    public static final String CAPTCHA_CHARSET =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static final String LOCALE_VIETNAMESE = "vi";
    public static final String LOCALE_ENGLISH = "en";
    public static final String BUNDLE_BASE_NAME = "resources.language";

    /**
     * Prevents instantiation of this utility constants class.
     */
    private Constants() {
        // Utility class constructor intentionally kept private.
    }
}
