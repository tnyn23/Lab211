package repository;

import java.util.List;
import model.Account;

public interface IEbankRepository {

    /**
     * Stores an authenticated account login session.
     */
    void saveAccount(Account targetAccount);

    /**
     * Returns a defensive copy of all stored account login sessions.
     */
    List<Account> findAllAccountList();

    /**
     * Returns the total number of stored account login sessions.
     */
    int countAccountList();
}
