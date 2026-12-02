package dto;

import java.util.Locale;

public class LoginRequestDTO {

    private final Locale locale;
    private final String accountNumber;
    private final String password;
    private final String generatedCaptcha;
    private final String inputCaptcha;

    /**
     * Khoi tao LoginRequestDTO chua toan bo du lieu dang nhap tu Main.
     */
    public LoginRequestDTO(
            Locale newLocale,
            String newAccountNumber,
            String newPassword,
            String newGeneratedCaptcha,
            String newInputCaptcha) {
        // Luu cac truong bat bien phuc vu kiem tra va xu ly o tang service.
        this.locale = newLocale;
        this.accountNumber = newAccountNumber;
        this.password = newPassword;
        this.generatedCaptcha = newGeneratedCaptcha;
        this.inputCaptcha = newInputCaptcha;
    }

    /**
     * Tra ve ngon ngu giao dien da chon.
     */
    public Locale getLocale() {
        return this.locale;
    }

    /**
     * Tra ve so tai khoan nguoi dung da nhap.
     */
    public String getAccountNumber() {
        return this.accountNumber;
    }

    /**
     * Tra ve mat khau nguoi dung da nhap.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Tra ve chuoi ma captcha he thong da sinh.
     */
    public String getGeneratedCaptcha() {
        return this.generatedCaptcha;
    }

    /**
     * Tra ve chuoi ma captcha nguoi dung da nhap.
     */
    public String getInputCaptcha() {
        return this.inputCaptcha;
    }
}
