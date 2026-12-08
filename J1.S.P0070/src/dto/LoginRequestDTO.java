package dto;

public class LoginRequestDTO {

    private final String accountNumber;
    private final String password;
    private final String languageCode;

    // Khoi tao du lieu yeu cau dang nhap tu Main sang Controller
    public LoginRequestDTO(
            String newAccountNumber,
            String newPassword,
            String newLanguageCode
    ) {
        this.accountNumber = newAccountNumber;
        this.password = newPassword;
        this.languageCode = newLanguageCode;
    }

    // Lay so tai khoan can dang nhap
    public String getAccountNumber() {
        return this.accountNumber;
    }

    // Lay mat khau can dang nhap
    public String getPassword() {
        return this.password;
    }

    // Lay ma ngon ngu da chon (vi hoac en)
    public String getLanguageCode() {
        return this.languageCode;
    }
}
