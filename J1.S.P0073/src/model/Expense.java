package model;

import java.time.LocalDate;

public class Expense {

    private int expenseId = 0;
    private LocalDate expenseDate = null;
    private double amount = 0.0;
    private String content = "";

    /**
     * Constructs an empty Expense entity with default values.
     */
    public Expense() {
        // Keep field defaults initialized at declaration.
    }

    /**
     * Constructs an Expense entity with all required properties.
     */
    public Expense(
            int newExpenseId,
            LocalDate newExpenseDate,
            double newAmount,
            String newContent
    ) {
        // Assign all fields from constructor arguments.
        this.expenseId = newExpenseId;
        this.expenseDate = newExpenseDate;
        this.amount = newAmount;
        this.content = newContent;
    }

    /**
     * Returns the unique expense Id.
     */
    public int getExpenseId() {
        // Return stored expense Id.
        return this.expenseId;
    }

    /**
     * Sets the unique expense Id.
     */
    public void setExpenseId(int newExpenseId) {
        // Update stored expense Id.
        this.expenseId = newExpenseId;
    }

    /**
     * Returns the expense date.
     */
    public LocalDate getExpenseDate() {
        // Return stored expense date.
        return this.expenseDate;
    }

    /**
     * Sets the expense date.
     */
    public void setExpenseDate(LocalDate newExpenseDate) {
        // Update stored expense date.
        this.expenseDate = newExpenseDate;
    }

    /**
     * Returns the expense amount.
     */
    public double getAmount() {
        // Return stored expense amount.
        return this.amount;
    }

    /**
     * Sets the expense amount.
     */
    public void setAmount(double newAmount) {
        // Update stored expense amount.
        this.amount = newAmount;
    }

    /**
     * Returns the expense content description.
     */
    public String getContent() {
        // Return stored expense content.
        return this.content;
    }

    /**
     * Sets the expense content description.
     */
    public void setContent(String newContent) {
        // Update stored expense content.
        this.content = newContent;
    }
}
