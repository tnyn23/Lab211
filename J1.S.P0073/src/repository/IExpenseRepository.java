package repository;

import java.util.List;
import model.Expense;

public interface IExpenseRepository {

    /**
     * Sinh Id chi phi duy nhat tang dan don dieu tiep theo.
     */
    int generateNextId();

    /**
     * Luu mot doi tuong Expense moi vao bo luu tru repository.
     */
    void saveExpense(Expense newExpense);

    /**
     * Xoa Expense co Id khop va tra ve true neu xoa thanh cong.
     */
    boolean deleteById(int targetId);

    /**
     * Tra ve ban sao phong ve cua tat ca doi tuong Expense da luu.
     */
    List<Expense> findAllExpenseList();
}
