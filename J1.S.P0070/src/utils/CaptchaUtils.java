package utils;

import constants.Constants;
import constants.Message;
import java.security.SecureRandom;

public final class CaptchaUtils {

    private static final SecureRandom RANDOM_GENERATOR = new SecureRandom();

    /**
     * Prevents instantiation of this captcha utility class.
     */
    private CaptchaUtils() {
        // Utility class constructor intentionally kept private.
    }

    /**
     * Generates a random alphanumeric captcha string of the requested length.
     */
    public static String generateCaptcha(int targetLength) {
        StringBuilder captchaBuilder = new StringBuilder();
        int charsetLength = Constants.CAPTCHA_CHARSET.length();
        int currentIndex = 0;
        int randomIndex = 0;
        char selectedChar = ' ';

        // Reject non-positive captcha lengths immediately.
        if (targetLength <= 0) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_CAPTCHA_LENGTH);
        }

        // Build captcha character by character using SecureRandom.
        for (currentIndex = 0; currentIndex < targetLength; currentIndex++) {
            randomIndex = CaptchaUtils.RANDOM_GENERATOR.nextInt(charsetLength);
            selectedChar = Constants.CAPTCHA_CHARSET.charAt(randomIndex);
            captchaBuilder.append(selectedChar);
        }

        return captchaBuilder.toString();
    }
}
