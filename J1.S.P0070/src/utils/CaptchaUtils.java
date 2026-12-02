package utils;

import constants.Constants;
import constants.Message;
import java.security.SecureRandom;

public final class CaptchaUtils {

    private static final SecureRandom RANDOM_GENERATOR = new SecureRandom();

    /**
     * Ngan khoi tao lop tien ich sinh ma captcha.
     */
    private CaptchaUtils() {
        // Giu constructor private cho lop tien ich.
    }

    /**
     * Sinh chuoi captcha ngau nhien gom chu va so theo do dai yeu cau.
     */
    public static String generateCaptcha(int targetLength) {
        StringBuilder captchaBuilder = new StringBuilder();
        int charsetLength = Constants.CAPTCHA_CHARSET.length();
        int currentIndex = 0;
        int randomIndex = 0;
        char selectedChar = ' ';

        // Tu choi ngay neu do dai captcha khong duong.
        if (targetLength <= 0) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_CAPTCHA_LENGTH);
        }

        // Ghep tung ky tu captcha ngau nhien bang SecureRandom.
        for (currentIndex = 0; currentIndex < targetLength; currentIndex++) {
            randomIndex = CaptchaUtils.RANDOM_GENERATOR.nextInt(charsetLength);
            selectedChar = Constants.CAPTCHA_CHARSET.charAt(randomIndex);
            captchaBuilder.append(selectedChar);
        }

        return captchaBuilder.toString();
    }
}
