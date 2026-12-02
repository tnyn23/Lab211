package repository;

import constants.Constants;
import java.util.ArrayList;
import java.util.List;
import model.Expense;

public class ExpenseRepository implements IExpenseRepository {

    private final List<Expense> expenseList = new ArrayList<>();
    private int lastAssignedId = Constants.INITIAL_ID_COUNTER;

    /**
     * Generates the next unique expense Id without reusing deleted Ids.
     */
    @Override
    public int generateNextId() {
        // Increment monotonic counter so deleted Ids are never reused.
        this.lastAssignedId = this.lastAssignedId + 1;
        return this.lastAssignedId;
    }

    /**
     * Saves a new Expense entity into the in-memory list.
     */
    @Override
    public void saveExpense(Expense newExpense) {
        // Append valid expense entity to storage.
        if (newExpense != null) {
            this.expenseList.add(newExpense);
        }
    }

    /**
     * Deletes an Expense matching targetId and returns whether deletion succeeded.
     */
    @Override
    public boolean deleteById(int targetId) {
        int foundIndex = -1;
        boolean isDeleted = false;

        // Locate matching expense index by Id.
        for (int index = 0; index < this.expenseList.size(); index++) {
            Expense currentExpense = this.expenseList.get(index);

            if (currentExpense.getExpenseId() == targetId) {
                foundIndex = index;
                break;
            }
        }

        // Remove located expense when found.
        if (foundIndex >= 0) {
            this.expenseList.remove(foundIndex);
            isDeleted = true;
        }

        return isDeleted;
    }

    /**
     * Returns a defensive copy of all stored Expense entities.
     */
    @Override
    public List<Expense> findAllExpenseList() {
        // Return a fresh copy to preserve repository encapsulation.
        return new ArrayList<>(this.expenseList);
    }
}
