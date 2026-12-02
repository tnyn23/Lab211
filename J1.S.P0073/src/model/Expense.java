package model;

import java.time.LocalDate;

public class Expense {

    private int expenseId = 0;
    private LocalDate expenseDate = null;
    private double amount = 0.0;
    private String content = "";

    /**
     * Khoi tao doi tuong Expense rong voi gia tri mac dinh.
     */
    public Expense() {
        // Giu nguyen cac gia tri mac dinh da khai bao o truong.
    }

    /**
     * Khoi tao doi tuong Expense voi day du thuoc tinh bat buoc.
     */
    public Expense(
            int newExpenseId,
            LocalDate newExpenseDate,
            double newAmount,
            String newContent
    ) {
        // Gan tat ca cac truong tu tham so constructor.
        this.expenseId = newExpenseId;
        this.expenseDate = newExpenseDate;
        this.amount = newAmount;
        this.content = newContent;
    }

    /**
     * Tra ve Id duy nhat cua khoan chi phi.
     */
    public int getExpenseId() {
        // Tra ve Id khoan chi phi da luu.
        return this.expenseId;
    }

    /**
     * Cap nhat Id duy nhat cua khoan chi phi.
     */
    public void setExpenseId(int newExpenseId) {
        // Gan Id khoan chi phi moi.
        this.expenseId = newExpenseId;
    }

    /**
     * Tra ve ngay cua khoan chi phi.
     */
    public LocalDate getExpenseDate() {
        // Tra ve ngay chi phi da luu.
        return this.expenseDate;
    }

    /**
     * Cap nhat ngay cua khoan chi phi.
     */
    public void setExpenseDate(LocalDate newExpenseDate) {
        // Gan ngay chi phi moi.
        this.expenseDate = newExpenseDate;
    }

    /**
     * Tra ve so tien cua khoan chi phi.
     */
    public double getAmount() {
        // Tra ve so tien chi phi da luu.
        return this.amount;
    }

    /**
     * Cap nhat so tien cua khoan chi phi.
     */
    public void setAmount(double newAmount) {
        // Gan so tien chi phi moi.
        this.amount = newAmount;
    }

    /**
     * Tra ve mo ta noi dung khoan chi phi.
     */
    public String getContent() {
        // Tra ve noi dung chi phi da luu.
        return this.content;
    }

    /**
     * Cap nhat mo ta noi dung khoan chi phi.
     */
    public void setContent(String newContent) {
        // Gan noi dung chi phi moi.
        this.content = newContent;
    }
}
