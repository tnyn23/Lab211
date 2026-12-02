package service;

import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import dto.ExpenseSummaryResponseDTO;
import exception.ExpenseBusinessException;

public interface IExpenseService {

    /**
     * Kiem tra hop le, them khoan chi phi moi va tra ve ResponseDTO.
     */
    ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException;

    /**
     * Lay tat ca khoan chi phi cung tong so tien da cong don.
     */
    ExpenseSummaryResponseDTO getAllExpenses();

    /**
     * Xoa khoan chi phi theo Id duoc truyen trong RequestDTO.
     */
    void deleteExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException;
}
