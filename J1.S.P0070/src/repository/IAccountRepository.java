package repository;

import model.Account;

public interface IAccountRepository {

    // Tim tai khoan khop so tai khoan va mat khau
    Account findByCredentials(String accountNumber, String password);
}
