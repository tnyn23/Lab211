package dto;

import java.util.ArrayList;
import java.util.List;

public class ExpenseSummaryResponseDTO {

    private List<ExpenseResponseDTO> expenseList = new ArrayList<>();
    private double totalAmount = 0.0;

    /**
     * Khoi tao ExpenseSummaryResponseDTO gom danh sach chi phi va tong tien.
     */
    public ExpenseSummaryResponseDTO(
            List<ExpenseResponseDTO> newExpenseList,
            double newTotalAmount
    ) {
        // Sao chep phong ve khi danh sach khac null de dam bao tinh dong goi.
        if (newExpenseList != null) {
            this.expenseList = new ArrayList<>(newExpenseList);
        }

        this.totalAmount = newTotalAmount;
    }

    /**
     * Tra ve ban sao phong ve cua danh sach phan hoi chi phi.
     */
    public List<ExpenseResponseDTO> getExpenseList() {
        // Tra ve ban sao moi de bao ve trang thai danh sach noi bo.
        return new ArrayList<>(this.expenseList);
    }

    /**
     * Thay the danh sach chi phi luu tru bang mot ban sao phong ve.
     */
    public void setExpenseList(List<ExpenseResponseDTO> newExpenseList) {
        // Sao chep danh sach hoac dat lai thanh rong khi tham so bi null.
        if (newExpenseList != null) {
            this.expenseList = new ArrayList<>(newExpenseList);
        } else {
            this.expenseList = new ArrayList<>();
        }
    }

    /**
     * Tra ve tong so tien cua tat ca khoan chi phi.
     */
    public double getTotalAmount() {
        // Tra ve tong so tien da luu.
        return this.totalAmount;
    }

    /**
     * Cap nhat tong so tien cua tat ca khoan chi phi.
     */
    public void setTotalAmount(double newTotalAmount) {
        // Gan tong so tien moi.
        this.totalAmount = newTotalAmount;
    }
}
