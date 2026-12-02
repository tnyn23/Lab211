package dto;

import java.util.Locale;

public class LoginRequestDTO {

    private final Locale locale;
    private final String accountNumber;
    private final String password;
    private final String generatedCaptcha;
    private final String inputCaptcha;

    /**
     * Constructs a LoginRequestDTO carrying all login input data from Main.
     */
    public LoginRequestDTO(
            Locale newLocale,
            String newAccountNumber,
            String newPassword,
            String newGeneratedCaptcha,
            String newInputCaptcha) {
        // Store immutable request fields for downstream validation and service use.
        this.locale = newLocale;
        this.accountNumber = newAccountNumber;
        this.password = newPassword;
        this.generatedCaptcha = newGeneratedCaptcha;
        this.inputCaptcha = newInputCaptcha;
    }

    /**
     * Returns the selected UI locale.
     */
    public Locale getLocale() {
        return this.locale;
    }

    /**
     * Returns the submitted account number.
     */
    public String getAccountNumber() {
        return this.accountNumber;
    }

    /**
     * Returns the submitted password.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Returns the generated captcha challenge string.
     */
    public String getGeneratedCaptcha() {
        return this.generatedCaptcha;
    }

    /**
     * Returns the captcha string entered by the user.
     */
    public String getInputCaptcha() {
        return this.inputCaptcha;
    }
}
