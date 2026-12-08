package model;

public class Account {

    private final String accountNumber;
    private final String password;

    // Khoi tao doi tuong tai khoan ngan hang
    public Account(String newAccountNumber, String newPassword) {
        this.accountNumber = newAccountNumber;
        this.password = newPassword;
    }

    // Lay so tai khoan 10 chu so
    public String getAccountNumber() {
        return this.accountNumber;
    }

    // Lay mat khau tai khoan
    public String getPassword() {
        return this.password;
    }
}
