package service;

import dto.SalaryAdjustRequestDTO;
import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import exception.WorkerBusinessException;
import java.util.List;

public interface IWorkerService {

    /**
     * Validates business rules and adds a new worker.
     */
    void addWorker(WorkerRequestDTO requestDto) throws WorkerBusinessException;

    /**
     * Increases a worker salary and records an UP salary history entry.
     */
    void increaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException;

    /**
     * Decreases a worker salary while keeping it positive and records DOWN history.
     */
    void decreaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException;

    /**
     * Returns all salary adjustment records sorted ascending by workerId.
     */
    List<SalaryHistoryResponseDTO> getSortedSalaryHistoryList();
}
