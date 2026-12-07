package controller;

import constants.Message;
import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import java.util.List;
import service.ExpenseService;
import view.ExpenseView;

public class ExpenseController {

    private final ExpenseService service = new ExpenseService();
    private final ExpenseView view = new ExpenseView();

    // Khoi tao ExpenseController mac dinh
    public ExpenseController() {
    }

    // Them khoan chi phi moi va bao thanh cong qua View
    public void addExpense(ExpenseRequestDTO dto) {
        this.service.addExpense(dto);
        this.view.setMessage(Message.ADD_SUCCESS);
        this.view.display();
    }

    // Hien thi danh sach chi phi va tong tien qua View 1 lan
    public void displayExpenses() {
        List<ExpenseResponseDTO> expenseList = this.service.getExpenseList();
        double total = this.service.calculateTotal(expenseList);

        this.view.setDataList(expenseList);
        this.view.setTotalAmount(total);
        this.view.display();
    }

    // Xoa khoan chi phi theo Id va bao thanh cong qua View
    public void deleteExpense(ExpenseRequestDTO dto) throws Exception {
        this.service.deleteExpense(dto);
        this.view.setMessage(Message.DELETE_SUCCESS);
        this.view.display();
    }
}
