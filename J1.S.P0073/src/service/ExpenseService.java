package service;

import constants.Message;
import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import java.util.ArrayList;
import java.util.List;
import model.Expense;
import repository.ExpenseRepository;
import repository.IExpenseRepository;

public class ExpenseService {

    // Phu thuoc vao interface IExpenseRepository (D trong SOLID)
    private final IExpenseRepository expenseRepository;

    // Khoi tao ExpenseService voi ExpenseRepository mac dinh
    public ExpenseService() {
        this.expenseRepository = new ExpenseRepository();
    }

    // Luu danh sach cac khoan chi phi hop le vao repository
    public void addExpenses(List<ExpenseRequestDTO> expenseRequestList) {
        // Duyet tung DTO va day xuong repository luu tru
        for (ExpenseRequestDTO item : expenseRequestList) {
            this.expenseRepository.save(item);
        }
    }

    // Xoa khoan chi phi theo Id hoac bao loi neu kho rong / khong ton tai
    public void deleteExpense(ExpenseRequestDTO dto) throws Exception {
        boolean isDeleted = false;

        // Bao loi neu danh sach chi phi dang trong
        if (this.expenseRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_LIST);
        }

        isDeleted = this.expenseRepository.deleteById(dto.getId());

        // Bao loi neu khong tim thay Id can xoa trong danh sach
        if (!isDeleted) {
            throw new Exception(Message.EXPENSE_NOT_FOUND);
        }
    }

    // Chuyen danh sach Expense trong kho sang ResponseDTO
    public List<ExpenseResponseDTO> getExpenseList() throws Exception {
        List<ExpenseResponseDTO> resultList = new ArrayList<>();
        List<Expense> storedList = null;

        // Bao loi neu danh sach chi phi dang trong
        if (this.expenseRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_LIST);
        }

        storedList = this.expenseRepository.findAll();

        // Map tung doi tuong Expense sang ExpenseResponseDTO
        for (Expense item : storedList) {
            resultList.add(new ExpenseResponseDTO(
                    item.getId(),
                    item.getDate(),
                    item.getAmount(),
                    item.getContent()
            ));
        }

        return resultList;
    }

    // Nghiep vu tinh tong so tien cua toan bo danh sach chi phi
    public double calculateTotal(List<ExpenseResponseDTO> dataList) {
        double total = 0.0;

        // Cong don so tien cua tung khoan chi phi
        for (ExpenseResponseDTO item : dataList) {
            total = (total + item.getAmount());
        }

        return total;
    }
}
