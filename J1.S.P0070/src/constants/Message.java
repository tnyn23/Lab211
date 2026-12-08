package constants;

public final class Message {

    // Ngan khoi tao doi tuong Message
    private Message() {
    }

    public static final String MENU = """
            ------- Login Program -------
            1. Vietnamese
            2. English
            3. Exit""";

    public static final String ENTER_CHOICE = "Please choice one option: ";
    public static final String EMPTY_INPUT = "Input cannot be empty!";
    public static final String INVALID_NUMBER = "Invalid number!";
    public static final String INVALID_RANGE = "Choice must be from %d to %d!";

    public static final String KEY_ACCOUNT = "prompt.account";
    public static final String KEY_PASSWORD = "prompt.password";
    public static final String KEY_CAPTCHA = "label.captcha";
    public static final String KEY_CAPTCHA_INPUT = "prompt.captcha";
    public static final String KEY_ERR_ACCOUNT = "error.account";
    public static final String KEY_ERR_PASSWORD = "error.password";
    public static final String KEY_ERR_CAPTCHA = "error.captcha";
    public static final String KEY_LOGIN_SUCCESS = "login.success";
    public static final String KEY_LOGIN_FAIL = "login.fail";
}
