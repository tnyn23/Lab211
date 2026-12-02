package repository;

import java.util.ArrayList;
import java.util.List;
import model.Account;

public class EbankRepository implements IEbankRepository {

    private final List<Account> accountList;

    /**
     * Constructs an EbankRepository with an empty in-memory session list.
     */
    public EbankRepository() {
        // Initialize underlying list storing authenticated login sessions.
        this.accountList = new ArrayList<>();
    }

    /**
     * Appends an authenticated account session into storage.
     */
    @Override
    public void saveAccount(Account targetAccount) {
        // Store valid non-null account session record.
        if (targetAccount != null) {
            this.accountList.add(targetAccount);
        }
    }

    /**
     * Returns a defensive copy of all recorded login sessions.
     */
    @Override
    public List<Account> findAllAccountList() {
        // Return copy so callers cannot mutate repository storage directly.
        return new ArrayList<>(this.accountList);
    }

    /**
     * Returns the total count of recorded login sessions.
     */
    @Override
    public int countAccountList() {
        return this.accountList.size();
    }
}
