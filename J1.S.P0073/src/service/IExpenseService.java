package service;

import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import dto.ExpenseSummaryResponseDTO;
import exception.ExpenseBusinessException;

public interface IExpenseService {

    /**
     * Validates and adds a new expense, returning its response representation.
     */
    ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException;

    /**
     * Retrieves all expenses along with their aggregated total amount.
     */
    ExpenseSummaryResponseDTO getAllExpenses();

    /**
     * Deletes an expense identified by the Id inside the request DTO.
     */
    void deleteExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException;
}
