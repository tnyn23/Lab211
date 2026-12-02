package repository;

import java.util.List;
import model.SalaryHistory;
import model.Worker;

public interface IWorkerRepository {

    /**
     * Persists a new Worker entity into repository storage.
     */
    void saveWorker(Worker newWorker);

    /**
     * Finds a Worker by Id ignoring letter case, or returns null if absent.
     */
    Worker findWorkerById(String targetId);

    /**
     * Checks whether a Worker with the given Id already exists.
     */
    boolean existsById(String targetId);

    /**
     * Persists a SalaryHistory adjustment record into repository storage.
     */
    void saveSalaryHistory(SalaryHistory newHistory);

    /**
     * Returns a defensive copy of all stored SalaryHistory records.
     */
    List<SalaryHistory> findAllHistoryList();
}
