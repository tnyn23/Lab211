package repository;

import java.util.List;
import model.Expense;

public interface IExpenseRepository {

    /**
     * Generates the next monotonically increasing unique expense Id.
     */
    int generateNextId();

    /**
     * Persists a new Expense entity into repository storage.
     */
    void saveExpense(Expense newExpense);

    /**
     * Removes an Expense matching the given Id and returns true if deleted.
     */
    boolean deleteById(int targetId);

    /**
     * Returns a defensive copy of all stored Expense entities.
     */
    List<Expense> findAllExpenseList();
}
