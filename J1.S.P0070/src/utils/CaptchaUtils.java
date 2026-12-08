package utils;

import constants.Constants;
import java.util.Random;

public final class CaptchaUtils {

    // Ngan khoi tao doi tuong CaptchaUtils
    private CaptchaUtils() {
    }

    // Sinh ngau nhien chuoi Captcha gom 6 ky tu chu va so
    public static String generateCaptcha() {
        Random random = new Random();
        StringBuilder builder = new StringBuilder();
        int poolLength = Constants.CAPTCHA_CHARS.length();

        // Lay ngau nhien tung ky tu ghep vao StringBuilder
        for (int index = 0; index < Constants.CAPTCHA_LENGTH; index++) {
            int randomIndex = random.nextInt(poolLength);

            builder.append(Constants.CAPTCHA_CHARS.charAt(randomIndex));
        }

        return builder.toString();
    }
}
