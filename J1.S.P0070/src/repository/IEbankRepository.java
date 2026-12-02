package repository;

import java.util.List;
import model.Account;

public interface IEbankRepository {

    /**
     * Luu mot phien dang nhap tai khoan da xac thuc.
     */
    void saveAccount(Account targetAccount);

    /**
     * Tra ve ban sao bao ve cua tat ca phien dang nhap da luu.
     */
    List<Account> findAllAccountList();

    /**
     * Tra ve tong so phien dang nhap da luu trong kho.
     */
    int countAccountList();
}
