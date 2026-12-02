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
     * Constructs ExpenseController with default repository, service, and view.
     */
    public ExpenseController() {
        IExpenseRepository defaultRepository = new ExpenseRepository();

        // Wire default MVC layers without exposing lower layers to Main.
        this.expenseService = new ExpenseService(defaultRepository);
        this.expenseView = new ExpenseView();
    }

    /**
     * Constructs ExpenseController with injected service and view dependencies.
     */
    public ExpenseController(
            IExpenseService newExpenseService,
            ExpenseView newExpenseView
    ) {
        // Store injected dependencies for testability and decoupling.
        this.expenseService = newExpenseService;
        this.expenseView = newExpenseView;
    }

    /**
     * Handles adding a new expense and renders the result once.
     */
    public void handleAddExpense(ExpenseRequestDTO requestDto) {
        StringBuilder messageBuilder = new StringBuilder();
        ExpenseResponseDTO createdDto = null;

        // Invoke service to validate and persist expense.
        try {
            createdDto = this.expenseService.addExpense(requestDto);
            messageBuilder.append(Message.SUCCESS_ADD);
            messageBuilder.append(createdDto.getExpenseId());
        } catch (ExpenseBusinessException ex) {
            messageBuilder.append(ex.getMessage());
        }

        // Send result message to view and render once.
        this.expenseView.setMessage(messageBuilder.toString());
        this.expenseView.render();
    }

    /**
     * Handles displaying all expenses with total amount and renders once.
     */
    public void handleDisplayExpenses() {
        ExpenseSummaryResponseDTO summaryDto = this.expenseService.getAllExpenses();

        // Pass summary ResponseDTO to view and render once.
        this.expenseView.setSummaryResponse(summaryDto);
        this.expenseView.render();
    }

    /**
     * Handles deleting an expense by Id and renders the outcome once.
     */
    public void handleDeleteExpense(ExpenseRequestDTO requestDto) {
        String resultMessage = "";

        // Invoke service to remove target expense.
        try {
            this.expenseService.deleteExpense(requestDto);
            resultMessage = Message.SUCCESS_DELETE;
        } catch (ExpenseBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Send outcome message to view and render once.
        this.expenseView.setMessage(resultMessage);
        this.expenseView.render();
    }
}
