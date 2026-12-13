package service;

import constants.Constants;
import constants.Message;
import dto.ExpenseRequestDTO;
import dto.ExpenseResponseDTO;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import model.Expense;
import repository.ExpenseRepository;
import repository.IExpenseRepository;
import utils.Validation;

public class ExpenseService {

    // Phu thuoc vao interface IExpenseRepository (D trong SOLID)
    private final IExpenseRepository expenseRepository;

    // Khoi tao ExpenseService voi ExpenseRepository mac dinh
    public ExpenseService() {
        this.expenseRepository = new ExpenseRepository();
    }

    // Doc chi phi tu file, luu cac dong hop le va tong hop toan bo dong loi
    public void addExpense(ExpenseRequestDTO dto) throws Exception {
        File file = new File(dto.getFilePath());
        List<ExpenseRequestDTO> validList = new ArrayList<>();
        StringBuilder errorBuilder = new StringBuilder();

        // Bao loi neu duong dan khong ton tai hoac la thu muc
        if (!file.exists() || !file.isFile()) {
            throw new Exception(Message.FILE_NOT_FOUND);
        }

        // Mo va tu dong dong file an toan bang try-with-resources
        try (BufferedReader reader = new BufferedReader(
                new FileReader(file, StandardCharsets.UTF_8))) {
            String line = "";
            int lineNumber = 0;

            // Doc va kiem tra tung dong trong file
            while ((line = reader.readLine()) != null) {
                lineNumber = (lineNumber + 1);

                // Bo qua cac dong chi chua khoang trang
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Tach cot va kiem tra du lieu cua dong hien tai
                try {
                    String [] partArray = line.split(
                            Constants.FILE_DELIMITER,
                            Constants.SPLIT_LIMIT
                    );
                    ExpenseRequestDTO itemDto = new ExpenseRequestDTO();

                    // Bao loi neu dong thieu hoac thua 3 cot Date, Amount, Content
                    if (partArray.length != Constants.EXPECTED_COLUMNS) {
                        throw new Exception(Message.INVALID_LINE_FORMAT);
                    }

                    itemDto.setDate(Validation.getStrictDate(partArray[0]));
                    itemDto.setAmount(Validation.getPositiveDouble(partArray[1]));
                    itemDto.setContent(Validation.getString(partArray[2]));
                    validList.add(itemDto);
                } catch (Exception e) {
                    // Xuong dong giua cac thong bao loi trong StringBuilder
                    if (errorBuilder.length() > 0) {
                        errorBuilder.append("\n");
                    }

                    errorBuilder.append(String.format(
                            Message.FILE_LINE_ERROR,
                            lineNumber,
                            e.getMessage()
                    ));
                }
            }
        } catch (IOException e) {
            // Bao loi neu qua trinh doc file gap su co I/O
            throw new Exception(Message.FILE_READ_ERROR);
        }

        // Bao loi neu file rong hoac chi toan dong trang
        if (validList.isEmpty() && (errorBuilder.length() == 0)) {
            throw new Exception(Message.EMPTY_FILE);
        }

        // Luu cac dong Happy Case hop le vao repository ngay trong 1 lan doc
        for (ExpenseRequestDTO item : validList) {
            this.expenseRepository.save(item);
        }

        // In toan bo danh sach cac dong bi loi ra man hinh
        if (errorBuilder.length() > 0) {
            throw new Exception(errorBuilder.toString());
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
