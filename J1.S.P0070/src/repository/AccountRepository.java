package repository;

import java.util.ArrayList;
import java.util.List;
import model.Account;

public class AccountRepository implements IAccountRepository {

    private final List<Account> accountList = new ArrayList<>();

    // Khoi tao kho tai khoan mau de kiem tra dang nhap
    public AccountRepository() {
        this.accountList.add(new Account("0123456789", "abc123456"));
        this.accountList.add(new Account("1234567890", "pass1234"));
        this.accountList.add(new Account("0987654321", "ebank2026"));
    }

    // Doi chieu so tai khoan va mat khau trong accountList
    @Override
    public Account findByCredentials(String accountNumber, String password) {
        // Duyet danh sach tai khoan de tim ban ghi khop thong tin
        for (Account item : this.accountList) {
            boolean matchAccount = item.getAccountNumber().equals(accountNumber);
            boolean matchPassword = item.getPassword().equals(password);

            // Tra ve tai khoan ngay khi trung khop ca hai truong
            if (matchAccount && matchPassword) {
                return item;
            }
        }

        return null;
    }
}
