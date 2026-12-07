package repository;

import java.util.ArrayList;
import java.util.List;
import model.Expense;

public class ExpenseRepository implements IExpenseRepository {

    private final List<Expense> expenseList = new ArrayList<>();
    private int lastId = 0;

    // Khoi tao kho luu tru ExpenseRepository
    public ExpenseRepository() {
    }

    // Tang bo dem de sinh ma Id moi khong bi trung khi da xoa
    @Override
    public int generateNextId() {
        this.lastId = (this.lastId + 1);
        return this.lastId;
    }

    // Them doi tuong Expense moi vao expenseList
    @Override
    public void save(Expense expense) {
        this.expenseList.add(expense);
    }

    // Xoa khoan chi phi co ma Id trung khop
    @Override
    public boolean deleteById(int expenseId) {
        return this.expenseList.removeIf(item -> (item.getId() == expenseId));
    }

    // Tra ve ban sao danh sach toan bo khoan chi phi
    @Override
    public List<Expense> findAll() {
        return new ArrayList<>(this.expenseList);
    }
}
