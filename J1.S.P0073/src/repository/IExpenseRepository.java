package repository;

import java.util.List;
import model.Expense;

public interface IExpenseRepository {

    // Sinh ma Id tu tang duy nhat khong tai su dung
    int generateNextId();

    // Luu khoan chi phi moi vao kho du lieu
    void save(Expense expense);

    // Xoa khoan chi phi theo ma Id
    boolean deleteById(int expenseId);

    // Lay danh sach toan bo khoan chi phi
    List<Expense> findAll();
}
