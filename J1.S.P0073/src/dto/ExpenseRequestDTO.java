package dto;

import java.time.LocalDate;

public class ExpenseRequestDTO {

    private int expenseId = 0;
    private LocalDate expenseDate = null;
    private double amount = 0.0;
    private String content = "";

    /**
     * Constructs an empty ExpenseRequestDTO with default values.
     */
    public ExpenseRequestDTO() {
        // Keep field defaults initialized at declaration.
    }

    /**
     * Returns the target expense Id.
     */
    public int getExpenseId() {
        // Return stored expense Id.
        return this.expenseId;
    }

    /**
     * Sets the target expense Id.
     */
    public void setExpenseId(int newExpenseId) {
        // Update target expense Id.
        this.expenseId = newExpenseId;
    }

    /**
     * Returns the requested expense date.
     */
    public LocalDate getExpenseDate() {
        // Return stored expense date.
        return this.expenseDate;
    }

    /**
     * Sets the requested expense date.
     */
    public void setExpenseDate(LocalDate newExpenseDate) {
        // Update requested expense date.
        this.expenseDate = newExpenseDate;
    }

    /**
     * Returns the requested expense amount.
     */
    public double getAmount() {
        // Return stored expense amount.
        return this.amount;
    }

    /**
     * Sets the requested expense amount.
     */
    public void setAmount(double newAmount) {
        // Update requested expense amount.
        this.amount = newAmount;
    }

    /**
     * Returns the requested expense content.
     */
    public String getContent() {
        // Return stored expense content.
        return this.content;
    }

    /**
     * Sets the requested expense content.
     */
    public void setContent(String newContent) {
        // Update requested expense content.
        this.content = newContent;
    }
}
