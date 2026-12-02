package repository;

import java.util.ArrayList;
import java.util.List;
import model.SalaryHistory;
import model.Worker;

public class WorkerRepository implements IWorkerRepository {

    private final List<Worker> workerList = new ArrayList<>();
    private final List<SalaryHistory> historyList = new ArrayList<>();

    /**
     * Saves a new Worker entity into the in-memory worker list.
     */
    @Override
    public void saveWorker(Worker newWorker) {
        // Store worker entity when non-null.
        if (newWorker != null) {
            this.workerList.add(newWorker);
        }
    }

    /**
     * Searches for a Worker matching targetId without case sensitivity.
     */
    @Override
    public Worker findWorkerById(String targetId) {
        Worker foundWorker = null;

        // Return null immediately when targetId is missing.
        if (targetId == null) {
            return foundWorker;
        }

        // Scan worker list for case-insensitive Id match.
        for (Worker currentWorker : this.workerList) {
            if (currentWorker.getWorkerId().equalsIgnoreCase(targetId)) {
                foundWorker = currentWorker;
                break;
            }
        }

        return foundWorker;
    }

    /**
     * Checks whether any stored Worker has an Id matching targetId.
     */
    @Override
    public boolean existsById(String targetId) {
        Worker matchedWorker = this.findWorkerById(targetId);

        // Return true when a matching worker exists.
        return matchedWorker != null;
    }

    /**
     * Appends a SalaryHistory record into the in-memory history list.
     */
    @Override
    public void saveSalaryHistory(SalaryHistory newHistory) {
        // Store salary history entry when non-null.
        if (newHistory != null) {
            this.historyList.add(newHistory);
        }
    }

    /**
     * Returns a defensive copy of all SalaryHistory records.
     */
    @Override
    public List<SalaryHistory> findAllHistoryList() {
        // Return a fresh copy so callers cannot mutate internal storage.
        return new ArrayList<>(this.historyList);
    }
}
