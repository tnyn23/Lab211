package service;

import constants.Constants;
import constants.Message;
import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import dto.ExpenseSummaryResponseDTO;
import exception.ExpenseBusinessException;
import java.util.ArrayList;
import java.util.List;
import model.Expense;
import repository.IExpenseRepository;

public class ExpenseService implements IExpenseService {

    private final IExpenseRepository expenseRepository;

    /**
     * Constructs ExpenseService with the required repository dependency.
     */
    public ExpenseService(IExpenseRepository newExpenseRepository) {
        // Store injected repository reference.
        this.expenseRepository = newExpenseRepository;
    }

    /**
     * Validates business rules, saves a new expense, and returns its ResponseDTO.
     */
    @Override
    public ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException {
        int nextExpenseId = 0;
        Expense createdExpense = null;
        ExpenseResponseDTO responseDto = null;

        // Guard against null request DTO.
        if (requestDto == null) {
            throw new ExpenseBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Guard against missing date.
        if (requestDto.getExpenseDate() == null) {
            throw new ExpenseBusinessException(Message.ERROR_DATE);
        }

        // Guard against non-positive expense amount.
        if (Double.isNaN(requestDto.getAmount())
                || Double.isInfinite(requestDto.getAmount())
                || (requestDto.getAmount() <= Constants.MIN_AMOUNT)) {
            throw new ExpenseBusinessException(Message.ERROR_AMOUNT_POSITIVE);
        }

        // Guard against empty expense content.
        if ((requestDto.getContent() == null)
                || requestDto.getContent().trim().isEmpty()) {
            throw new ExpenseBusinessException(Message.ERROR_EMPTY);
        }

        // Generate unique Id, persist entity, and map to ResponseDTO.
        nextExpenseId = this.expenseRepository.generateNextId();
        createdExpense = new Expense(
                nextExpenseId,
                requestDto.getExpenseDate(),
                requestDto.getAmount(),
                requestDto.getContent().trim()
        );
        this.expenseRepository.saveExpense(createdExpense);
        responseDto = new ExpenseResponseDTO(
                createdExpense.getExpenseId(),
                createdExpense.getExpenseDate(),
                createdExpense.getAmount(),
                createdExpense.getContent()
        );

        return responseDto;
    }

    /**
     * Loads all expenses, maps them to ResponseDTOs, and computes total amount.
     */
    @Override
    public ExpenseSummaryResponseDTO getAllExpenses() {
        List<Expense> storedExpenseList = this.expenseRepository.findAllExpenseList();
        List<ExpenseResponseDTO> responseList = new ArrayList<>();
        double totalAmount = Constants.INITIAL_TOTAL;

        // Convert each entity to DTO and accumulate total spending.
        for (Expense currentExpense : storedExpenseList) {
            ExpenseResponseDTO currentDto = new ExpenseResponseDTO(
                    currentExpense.getExpenseId(),
                    currentExpense.getExpenseDate(),
                    currentExpense.getAmount(),
                    currentExpense.getContent()
            );
            responseList.add(currentDto);
            totalAmount = totalAmount + currentExpense.getAmount();
        }

        return new ExpenseSummaryResponseDTO(responseList, totalAmount);
    }

    /**
     * Deletes an expense by Id or throws ExpenseBusinessException when not found.
     */
    @Override
    public void deleteExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException {
        boolean isDeleted = false;

        // Guard against null delete request.
        if (requestDto == null) {
            throw new ExpenseBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Attempt deletion in repository and fail if Id does not exist.
        isDeleted = this.expenseRepository.deleteById(requestDto.getExpenseId());

        if (!isDeleted) {
            throw new ExpenseBusinessException(Message.ERROR_EXPENSE_NOT_FOUND);
        }
    }
}
