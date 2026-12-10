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

    // Bao loi ngay neu kho chi phi dang trong
    public void checkEmpty() throws Exception {
        // Kiem tra trang thai rong cua repository
        if (this.expenseRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_LIST);
        }
    }

    // Day DTO sang repository xu ly sinh Id va luu khoan chi phi moi
    public void addExpense(ExpenseRequestDTO dto) {
        this.expenseRepository.save(dto);
    }

    // Xoa khoan chi phi theo Id hoac bao loi neu khong ton tai
    public void deleteExpense(ExpenseRequestDTO dto) throws Exception {
        boolean isDeleted = false;

        this.checkEmpty();
        isDeleted = this.expenseRepository.deleteById(dto.getId());

        // Bao loi neu khong tim thay Id can xoa trong danh sach
        if (!isDeleted) {
            throw new Exception(Message.EXPENSE_NOT_FOUND);
        }
    }

    // Chuyen danh sach Expense trong kho sang ResponseDTO
    public List<ExpenseResponseDTO> getExpenseList() {
        List<ExpenseResponseDTO> resultList = new ArrayList<>();
        List<Expense> storedList = this.expenseRepository.findAll();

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
