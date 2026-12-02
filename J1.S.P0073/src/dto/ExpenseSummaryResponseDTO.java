package dto;

import java.util.ArrayList;
import java.util.List;

public class ExpenseSummaryResponseDTO {

    private List<ExpenseResponseDTO> expenseList = new ArrayList<>();
    private double totalAmount = 0.0;

    /**
     * Constructs an ExpenseSummaryResponseDTO with expense list and total sum.
     */
    public ExpenseSummaryResponseDTO(
            List<ExpenseResponseDTO> newExpenseList,
            double newTotalAmount
    ) {
        // Copy list defensively when non-null to preserve encapsulation.
        if (newExpenseList != null) {
            this.expenseList = new ArrayList<>(newExpenseList);
        }

        this.totalAmount = newTotalAmount;
    }

    /**
     * Returns a defensive copy of the expense response list.
     */
    public List<ExpenseResponseDTO> getExpenseList() {
        // Return a fresh copy to protect internal list state.
        return new ArrayList<>(this.expenseList);
    }

    /**
     * Replaces the stored expense response list with a defensive copy.
     */
    public void setExpenseList(List<ExpenseResponseDTO> newExpenseList) {
        // Copy list defensively or reset to an empty list when null.
        if (newExpenseList != null) {
            this.expenseList = new ArrayList<>(newExpenseList);
        } else {
            this.expenseList = new ArrayList<>();
        }
    }

    /**
     * Returns the total amount across all expenses.
     */
    public double getTotalAmount() {
        // Return stored total amount.
        return this.totalAmount;
    }

    /**
     * Sets the total amount across all expenses.
     */
    public void setTotalAmount(double newTotalAmount) {
        // Update stored total amount.
        this.totalAmount = newTotalAmount;
    }
}
