package constants;

public final class Constants {

    public static final int MENU_VI = 1;
    public static final int MENU_EXIT = 3;

    public static final int CAPTCHA_LENGTH = 6;
    public static final String CAPTCHA_CHARS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static final String ACCOUNT_REGEX = "^\\d{10}$";
    public static final String PASSWORD_REGEX =
            "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,31}$";

    public static final String LANG_VI = "vi";
    public static final String LANG_EN = "en";
    public static final String BUNDLE_BASE = "resources.language";

    // Ngan khoi tao doi tuong Constants
    private Constants() {
    }
}
