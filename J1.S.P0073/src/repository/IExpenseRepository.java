package repository;

import dto.ExpenseRequestDTO;
import java.util.List;
import model.Expense;

public interface IExpenseRepository {

    // Tao Expense voi Id tu tang va luu vao kho du lieu
    void save(ExpenseRequestDTO dto);

    // Xoa khoan chi phi theo ma Id
    boolean deleteById(int expenseId);

    // Kiem tra kho du lieu co dang rong khong
    boolean isEmpty();

    // Lay danh sach toan bo khoan chi phi
    List<Expense> findAll();
}
