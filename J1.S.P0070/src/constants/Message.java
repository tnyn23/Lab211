package constants;

public final class Message {

    public static final String MAIN_MENU =
            "\n-------Login Program-------\n"
            + "1. Vietnamese\n"
            + "2. English\n"
            + "3. Exit";

    public static final String PROMPT_MENU_CHOICE = "Please choice one option: ";
    public static final String INFO_EXIT = "Exiting Ebank Login System. Goodbye!";

    public static final String ERROR_EMPTY_INPUT = "Error: Input cannot be empty.";
    public static final String ERROR_INVALID_INTEGER = "Error: Please enter a valid integer.";
    public static final String ERROR_MENU_RANGE =
            "Error: Choice must be between 1 and 3.";
    public static final String ERROR_NULL_REQUEST = "Error: Login request is missing.";
    public static final String ERROR_INVALID_CAPTCHA_LENGTH =
            "Error: Captcha length must be greater than zero.";

    public static final String KEY_HEADER_LOGIN = "header.login";
    public static final String KEY_PROMPT_ACCOUNT = "prompt.account";
    public static final String KEY_PROMPT_PASSWORD = "prompt.password";
    public static final String KEY_LABEL_CAPTCHA = "label.captcha";
    public static final String KEY_PROMPT_CAPTCHA = "prompt.captcha";
    public static final String KEY_ERROR_EMPTY = "error.empty";
    public static final String KEY_ERROR_ACCOUNT = "error.account";
    public static final String KEY_ERROR_PASSWORD = "error.password";
    public static final String KEY_ERROR_CAPTCHA = "error.captcha";
    public static final String KEY_SUCCESS_LOGIN = "success.login";
    public static final String KEY_LABEL_ACCOUNT_LOGGED = "label.account.logged";
    public static final String KEY_LABEL_SESSION_COUNT = "label.session.count";

    /**
     * Prevents instantiation of this message constants class.
     */
    private Message() {
        // Utility class constructor intentionally kept private.
    }
}
