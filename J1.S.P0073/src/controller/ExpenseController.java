package controller;

import constants.Message;
import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import dto.ExpenseSummaryResponseDTO;
import exception.ExpenseBusinessException;
import repository.ExpenseRepository;
import repository.IExpenseRepository;
import service.ExpenseService;
import service.IExpenseService;
import view.ExpenseView;

public class ExpenseController {

    private final IExpenseService expenseService;
    private final ExpenseView expenseView;

    /**
     * Khoi tao ExpenseController voi repository, service va view mac dinh.
     */
    public ExpenseController() {
        IExpenseRepository defaultRepository = new ExpenseRepository();

        // Noi cac tang MVC mac dinh ma khong de lo tang duoi cho Main.
        this.expenseService = new ExpenseService(defaultRepository);
        this.expenseView = new ExpenseView();
    }

    /**
     * Khoi tao ExpenseController voi service va view truyen tu ben ngoai.
     */
    public ExpenseController(
            IExpenseService newExpenseService,
            ExpenseView newExpenseView
    ) {
        // Luu cac phu thuoc duoc tiem de de kiem thu va tach biet tang.
        this.expenseService = newExpenseService;
        this.expenseView = newExpenseView;
    }

    /**
     * Xu ly them khoan chi phi moi va hien thi ket qua mot lan.
     */
    public void handleAddExpense(ExpenseRequestDTO requestDto) {
        StringBuilder messageBuilder = new StringBuilder();
        ExpenseResponseDTO createdDto = null;

        // Goi service de kiem tra hop le va luu khoan chi phi.
        try {
            createdDto = this.expenseService.addExpense(requestDto);
            messageBuilder.append(Message.SUCCESS_ADD);
            messageBuilder.append(createdDto.getExpenseId());
        } catch (ExpenseBusinessException ex) {
            messageBuilder.append(ex.getMessage());
        }

        // Gui thong bao ket qua sang view va hien thi mot lan.
        this.expenseView.setMessage(messageBuilder.toString());
        this.expenseView.render();
    }

    /**
     * Xu ly hien thi tat ca khoan chi phi kem tong tien mot lan.
     */
    public void handleDisplayExpenses() {
        ExpenseSummaryResponseDTO summaryDto = this.expenseService.getAllExpenses();

        // Truyen ResponseDTO tong hop sang view va hien thi mot lan.
        this.expenseView.setSummaryResponse(summaryDto);
        this.expenseView.render();
    }

    /**
     * Xu ly xoa khoan chi phi theo Id va hien thi ket qua mot lan.
     */
    public void handleDeleteExpense(ExpenseRequestDTO requestDto) {
        String resultMessage = "";

        // Goi service de xoa khoan chi phi muc tieu.
        try {
            this.expenseService.deleteExpense(requestDto);
            resultMessage = Message.SUCCESS_DELETE;
        } catch (ExpenseBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Gui thong bao ket qua sang view va hien thi mot lan.
        this.expenseView.setMessage(resultMessage);
        this.expenseView.render();
    }
}
