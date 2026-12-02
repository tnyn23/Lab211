package model;

public class Account {

    private String accountNumber = "";
    private String password = "";
    private String languageCode = "";

    /**
     * Constructs an Account with account number, password, and language code.
     */
    public Account(String newAccountNumber, String newPassword, String newLanguageCode) {
        // Initialize account entity fields from validated parameters.
        this.accountNumber = newAccountNumber;
        this.password = newPassword;
        this.languageCode = newLanguageCode;
    }

    /**
     * Returns the 10-digit account number.
     */
    public String getAccountNumber() {
        return this.accountNumber;
    }

    /**
     * Updates the account number.
     */
    public void setAccountNumber(String newAccountNumber) {
        // Assign new account number value to this entity.
        this.accountNumber = newAccountNumber;
    }

    /**
     * Returns the account password.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Updates the account password.
     */
    public void setPassword(String newPassword) {
        // Assign new password value to this entity.
        this.password = newPassword;
    }

    /**
     * Returns the ISO language code used for this login session.
     */
    public String getLanguageCode() {
        return this.languageCode;
    }

    /**
     * Updates the ISO language code used for this login session.
     */
    public void setLanguageCode(String newLanguageCode) {
        // Assign new language code to this account session entity.
        this.languageCode = newLanguageCode;
    }
}
