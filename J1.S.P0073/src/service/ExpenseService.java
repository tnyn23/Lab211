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
     * Khoi tao ExpenseService voi phu thuoc repository bat buoc.
     */
    public ExpenseService(IExpenseRepository newExpenseRepository) {
        // Luu tham chieu repository duoc tiem vao.
        this.expenseRepository = newExpenseRepository;
    }

    /**
     * Kiem tra quy tac nghiep vu, luu chi phi moi va tra ve ResponseDTO.
     */
    @Override
    public ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException {
        int nextExpenseId = 0;
        Expense createdExpense = null;
        ExpenseResponseDTO responseDto = null;

        // Chan RequestDTO bi null.
        if (requestDto == null) {
            throw new ExpenseBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Chan truong hop thieu ngay chi phi.
        if (requestDto.getExpenseDate() == null) {
            throw new ExpenseBusinessException(Message.ERROR_DATE);
        }

        // Chan so tien chi phi khong duong hoac khong huu han.
        if (Double.isNaN(requestDto.getAmount())
                || Double.isInfinite(requestDto.getAmount())
                || (requestDto.getAmount() <= Constants.MIN_AMOUNT)) {
            throw new ExpenseBusinessException(Message.ERROR_AMOUNT_POSITIVE);
        }

        // Chan noi dung chi phi bi rong.
        if ((requestDto.getContent() == null)
                || requestDto.getContent().trim().isEmpty()) {
            throw new ExpenseBusinessException(Message.ERROR_EMPTY);
        }

        // Sinh Id duy nhat, luu entity va chuyen sang ResponseDTO.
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
     * Tai tat ca chi phi, chuyen sang ResponseDTO va tinh tong so tien.
     */
    @Override
    public ExpenseSummaryResponseDTO getAllExpenses() {
        List<Expense> storedExpenseList = this.expenseRepository.findAllExpenseList();
        List<ExpenseResponseDTO> responseList = new ArrayList<>();
        double totalAmount = Constants.INITIAL_TOTAL;

        // Chuyen tung entity sang DTO va cong don tong chi phi.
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
     * Xoa chi phi theo Id hoac nem ExpenseBusinessException neu khong tim thay.
     */
    @Override
    public void deleteExpense(ExpenseRequestDTO requestDto)
            throws ExpenseBusinessException {
        boolean isDeleted = false;

        // Chan yeu cau xoa bi null.
        if (requestDto == null) {
            throw new ExpenseBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Thuc hien xoa trong repository va bao loi neu Id khong ton tai.
        isDeleted = this.expenseRepository.deleteById(requestDto.getExpenseId());

        if (!isDeleted) {
            throw new ExpenseBusinessException(Message.ERROR_EXPENSE_NOT_FOUND);
        }
    }
}
