package model;

public class Account {

    private String accountNumber = "";
    private String password = "";
    private String languageCode = "";

    /**
     * Khoi tao Account voi so tai khoan, mat khau va ma ngon ngu.
     */
    public Account(String newAccountNumber, String newPassword, String newLanguageCode) {
        // Khoi tao cac thuoc tinh tai khoan tu tham so hop le.
        this.accountNumber = newAccountNumber;
        this.password = newPassword;
        this.languageCode = newLanguageCode;
    }

    /**
     * Tra ve so tai khoan gom 10 chu so.
     */
    public String getAccountNumber() {
        return this.accountNumber;
    }

    /**
     * Cap nhat so tai khoan.
     */
    public void setAccountNumber(String newAccountNumber) {
        // Gan so tai khoan moi cho thuc the.
        this.accountNumber = newAccountNumber;
    }

    /**
     * Tra ve mat khau tai khoan.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Cap nhat mat khau tai khoan.
     */
    public void setPassword(String newPassword) {
        // Gan mat khau moi cho thuc the.
        this.password = newPassword;
    }

    /**
     * Tra ve ma ngon ngu ISO su dung cho phien dang nhap nay.
     */
    public String getLanguageCode() {
        return this.languageCode;
    }

    /**
     * Cap nhat ma ngon ngu ISO su dung cho phien dang nhap nay.
     */
    public void setLanguageCode(String newLanguageCode) {
        // Gan ma ngon ngu moi cho thuc the phien dang nhap.
        this.languageCode = newLanguageCode;
    }
}
