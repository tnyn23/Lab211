package repository;

import dto.ExpenseRequestDTO;
import java.util.ArrayList;
import java.util.List;
import model.Expense;

public class ExpenseRepository implements IExpenseRepository {

    private final List<Expense> expenseList = new ArrayList<>();
    private int lastId = 0;

    // Khoi tao kho luu tru ExpenseRepository
    public ExpenseRepository() {
    }

    // Tu tang Id (khong dung lai Id da xoa), tao Expense tu DTO va luu vao kho
    @Override
    public void save(ExpenseRequestDTO dto) {
        Expense expense = null;

        this.lastId = (this.lastId + 1);
        expense = new Expense(
                this.lastId,
                dto.getDate(),
                dto.getAmount(),
                dto.getContent()
        );
        this.expenseList.add(expense);
    }

    // Xoa khoan chi phi co ma Id trung khop
    @Override
    public boolean deleteById(int expenseId) {
        return this.expenseList.removeIf(item -> (item.getId() == expenseId));
    }

    // Kiem tra expenseList co dang trong khong
    @Override
    public boolean isEmpty() {
        return this.expenseList.isEmpty();
    }

    // Dung interface List de chua va tra ve ban sao danh sach chi phi
    @Override
    public List<Expense> findAll() {
        List<Expense> copyExpenseList = new ArrayList<>(this.expenseList);

        return copyExpenseList;
    }
}
