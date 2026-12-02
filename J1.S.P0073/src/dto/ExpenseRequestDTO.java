package dto;

import java.time.LocalDate;

public class ExpenseRequestDTO {

    private int expenseId = 0;
    private LocalDate expenseDate = null;
    private double amount = 0.0;
    private String content = "";

    /**
     * Khoi tao ExpenseRequestDTO rong voi cac gia tri mac dinh.
     */
    public ExpenseRequestDTO() {
        // Giu nguyen cac gia tri mac dinh da khai bao o truong.
    }

    /**
     * Tra ve Id khoan chi phi muc tieu.
     */
    public int getExpenseId() {
        // Tra ve Id khoan chi phi da luu.
        return this.expenseId;
    }

    /**
     * Cap nhat Id khoan chi phi muc tieu.
     */
    public void setExpenseId(int newExpenseId) {
        // Gan Id khoan chi phi muc tieu moi.
        this.expenseId = newExpenseId;
    }

    /**
     * Tra ve ngay chi phi yeu cau.
     */
    public LocalDate getExpenseDate() {
        // Tra ve ngay chi phi da luu.
        return this.expenseDate;
    }

    /**
     * Cap nhat ngay chi phi yeu cau.
     */
    public void setExpenseDate(LocalDate newExpenseDate) {
        // Gan ngay chi phi yeu cau moi.
        this.expenseDate = newExpenseDate;
    }

    /**
     * Tra ve so tien chi phi yeu cau.
     */
    public double getAmount() {
        // Tra ve so tien chi phi da luu.
        return this.amount;
    }

    /**
     * Cap nhat so tien chi phi yeu cau.
     */
    public void setAmount(double newAmount) {
        // Gan so tien chi phi yeu cau moi.
        this.amount = newAmount;
    }

    /**
     * Tra ve noi dung chi phi yeu cau.
     */
    public String getContent() {
        // Tra ve noi dung chi phi da luu.
        return this.content;
    }

    /**
     * Cap nhat noi dung chi phi yeu cau.
     */
    public void setContent(String newContent) {
        // Gan noi dung chi phi yeu cau moi.
        this.content = newContent;
    }
}
