package repository;

import constants.Constants;
import java.util.ArrayList;
import java.util.List;
import model.Expense;

public class ExpenseRepository implements IExpenseRepository {

    private final List<Expense> expenseList = new ArrayList<>();
    private int lastAssignedId = Constants.INITIAL_ID_COUNTER;

    /**
     * Sinh Id chi phi duy nhat tiep theo va khong tai su dung Id da xoa.
     */
    @Override
    public int generateNextId() {
        // Tang bo dem don dieu de khong bao gio dung lai Id da xoa.
        this.lastAssignedId = this.lastAssignedId + 1;
        return this.lastAssignedId;
    }

    /**
     * Luu mot doi tuong Expense moi vao danh sach trong bo nho.
     */
    @Override
    public void saveExpense(Expense newExpense) {
        // Them doi tuong chi phi hop le vao bo luu tru.
        if (newExpense != null) {
            this.expenseList.add(newExpense);
        }
    }

    /**
     * Xoa Expense theo targetId va tra ve ket qua xoa co thanh cong hay khong.
     */
    @Override
    public boolean deleteById(int targetId) {
        int foundIndex = -1;
        boolean isDeleted = false;

        // Tim chi so cua khoan chi phi khop Id.
        for (int index = 0; index < this.expenseList.size(); index++) {
            Expense currentExpense = this.expenseList.get(index);

            if (currentExpense.getExpenseId() == targetId) {
                foundIndex = index;
                break;
            }
        }

        // Xoa khoan chi phi tai vi tri tim thay.
        if (foundIndex >= 0) {
            this.expenseList.remove(foundIndex);
            isDeleted = true;
        }

        return isDeleted;
    }

    /**
     * Tra ve ban sao phong ve cua tat ca doi tuong Expense da luu.
     */
    @Override
    public List<Expense> findAllExpenseList() {
        // Tra ve ban sao moi de bao ve tinh dong goi cua repository.
        return new ArrayList<>(this.expenseList);
    }
}
