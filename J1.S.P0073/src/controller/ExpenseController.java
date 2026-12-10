package controller;

import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import java.util.List;
import service.ExpenseService;
import view.ExpenseView;

public class ExpenseController {

    private final ExpenseService expenseService = new ExpenseService();
    private final ExpenseView expenseView = new ExpenseView();

    // Khoi tao ExpenseController mac dinh
    public ExpenseController() {
    }

    // Kiem tra kho rong ngay dau chuc nang
    public void checkEmpty() throws Exception {
        this.expenseService.checkEmpty();
    }

    // Them khoan chi phi moi
    public void addExpense(ExpenseRequestDTO expenseRequest) {
        this.expenseService.addExpense(expenseRequest);
    }

    // Hien thi danh sach chi phi va tong tien qua View 1 lan
    public void displayExpenses() {
        List<ExpenseResponseDTO> expenseList =
                this.expenseService.getExpenseList();
        double totalAmount = this.expenseService.calculateTotal(expenseList);

        this.expenseView.setDataList(expenseList);
        this.expenseView.setTotalAmount(totalAmount);
        this.expenseView.display();
    }

    // Xoa khoan chi phi theo Id
    public void deleteExpense(ExpenseRequestDTO expenseRequest) throws Exception {
        this.expenseService.deleteExpense(expenseRequest);
    }
}
