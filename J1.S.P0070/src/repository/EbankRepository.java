package repository;

import java.util.ArrayList;
import java.util.List;
import model.Account;

public class EbankRepository implements IEbankRepository {

    private final List<Account> accountList;

    /**
     * Khoi tao EbankRepository voi danh sach phien dang nhap rong trong bo nho.
     */
    public EbankRepository() {
        // Khoi tao danh sach luu cac phien dang nhap da xac thuc.
        this.accountList = new ArrayList<>();
    }

    /**
     * Them mot phien tai khoan da xac thuc vao kho luu tru.
     */
    @Override
    public void saveAccount(Account targetAccount) {
        // Luu ban ghi phien tai khoan hop le khac null.
        if (targetAccount != null) {
            this.accountList.add(targetAccount);
        }
    }

    /**
     * Tra ve ban sao bao ve cua tat ca phien dang nhap da ghi nhan.
     */
    @Override
    public List<Account> findAllAccountList() {
        // Tra ve ban sao de ben goi khong sua truc tiep du lieu noi bo.
        return new ArrayList<>(this.accountList);
    }

    /**
     * Tra ve tong so phien dang nhap da ghi nhan.
     */
    @Override
    public int countAccountList() {
        return this.accountList.size();
    }
}
