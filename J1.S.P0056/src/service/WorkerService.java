package service;

import constants.Constants;
import constants.Message;
import constants.SalaryStatus;
import dto.SalaryAdjustRequestDTO;
import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import exception.WorkerBusinessException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.SalaryHistory;
import model.Worker;
import repository.IWorkerRepository;

public class WorkerService implements IWorkerService {

    private final IWorkerRepository workerRepository;

    /**
     * Constructs WorkerService with the required repository dependency.
     */
    public WorkerService(IWorkerRepository newWorkerRepository) {
        // Store injected repository reference.
        this.workerRepository = newWorkerRepository;
    }

    /**
     * Validates worker constraints and persists the new worker entity.
     */
    @Override
    public void addWorker(WorkerRequestDTO requestDto)
            throws WorkerBusinessException {
        String trimmedId = "";
        String trimmedName = "";
        String trimmedLocation = "";
        Worker createdWorker = null;

        // Guard against null request DTO.
        if (requestDto == null) {
            throw new WorkerBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Validate non-empty worker Id.
        if ((requestDto.getWorkerId() == null)
                || requestDto.getWorkerId().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        trimmedId = requestDto.getWorkerId().trim();

        // Reject duplicate worker Id regardless of letter case.
        if (this.workerRepository.existsById(trimmedId)) {
            throw new WorkerBusinessException(Message.ERROR_DUPLICATE_ID);
        }

        // Validate non-empty worker name.
        if ((requestDto.getWorkerName() == null)
                || requestDto.getWorkerName().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        trimmedName = requestDto.getWorkerName().trim();

        // Validate age within inclusive bounds [18, 50].
        if ((requestDto.getAge() < Constants.MIN_AGE)
                || (requestDto.getAge() > Constants.MAX_AGE)) {
            throw new WorkerBusinessException(Message.ERROR_INVALID_AGE);
        }

        // Validate salary strictly greater than 0.
        if (Double.isNaN(requestDto.getSalary())
                || Double.isInfinite(requestDto.getSalary())
                || (requestDto.getSalary() <= Constants.MIN_SALARY)) {
            throw new WorkerBusinessException(Message.ERROR_SALARY_POSITIVE);
        }

        // Validate non-empty work location.
        if ((requestDto.getWorkLocation() == null)
                || requestDto.getWorkLocation().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        trimmedLocation = requestDto.getWorkLocation().trim();

        // Construct and save the validated worker.
        createdWorker = new Worker(
                trimmedId,
                trimmedName,
                requestDto.getAge(),
                requestDto.getSalary(),
                trimmedLocation
        );
        this.workerRepository.saveWorker(createdWorker);
    }

    /**
     * Increases target worker salary and appends an UP history entry.
     */
    @Override
    public void increaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException {
        Worker targetWorker = null;
        double updatedSalary = 0.0;
        SalaryHistory historyRecord = null;

        // Validate request fields and find target worker.
        targetWorker = this.validateAndFindWorker(requestDto);

        // Compute increased salary and guard against floating-point overflow.
        updatedSalary = targetWorker.getSalary() + requestDto.getAdjustAmount();

        if (Double.isInfinite(updatedSalary)) {
            throw new WorkerBusinessException(Message.ERROR_SALARY_POSITIVE);
        }

        targetWorker.setSalary(updatedSalary);

        // Record UP salary adjustment history with current date.
        historyRecord = new SalaryHistory(
                targetWorker.getWorkerId(),
                targetWorker.getWorkerName(),
                targetWorker.getAge(),
                updatedSalary,
                SalaryStatus.UP,
                LocalDate.now()
        );
        this.workerRepository.saveSalaryHistory(historyRecord);
    }

    /**
     * Decreases target worker salary if remaining salary stays positive.
     */
    @Override
    public void decreaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException {
        Worker targetWorker = null;
        double updatedSalary = 0.0;
        SalaryHistory historyRecord = null;

        // Validate request fields and find target worker.
        targetWorker = this.validateAndFindWorker(requestDto);

        // Ensure decreasing salary does not reduce it to zero or below.
        updatedSalary = targetWorker.getSalary() - requestDto.getAdjustAmount();

        if (updatedSalary <= Constants.MIN_SALARY) {
            throw new WorkerBusinessException(Message.ERROR_INVALID_DOWN_AMOUNT);
        }

        // Apply new salary and save DOWN history record.
        targetWorker.setSalary(updatedSalary);
        historyRecord = new SalaryHistory(
                targetWorker.getWorkerId(),
                targetWorker.getWorkerName(),
                targetWorker.getAge(),
                updatedSalary,
                SalaryStatus.DOWN,
                LocalDate.now()
        );
        this.workerRepository.saveSalaryHistory(historyRecord);
    }

    /**
     * Returns salary adjustment history sorted ascending by workerId.
     */
    @Override
    public List<SalaryHistoryResponseDTO> getSortedSalaryHistoryList() {
        List<SalaryHistory> historyList = this.workerRepository.findAllHistoryList();
        List<SalaryHistoryResponseDTO> responseList = new ArrayList<>();

        // Sort defensive copy without mutating repository internal list.
        Collections.sort(historyList);

        // Map each history entity into a ResponseDTO.
        for (SalaryHistory currentHistory : historyList) {
            SalaryHistoryResponseDTO currentDto = new SalaryHistoryResponseDTO(
                    currentHistory.getWorkerId(),
                    currentHistory.getWorkerName(),
                    currentHistory.getAge(),
                    currentHistory.getSalary(),
                    currentHistory.getStatus(),
                    currentHistory.getAdjustDate()
            );
            responseList.add(currentDto);
        }

        return responseList;
    }

    /**
     * Validates a salary adjustment request and resolves the target Worker.
     */
    private Worker validateAndFindWorker(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException {
        String trimmedId = "";
        Worker targetWorker = null;

        // Guard against null adjustment request.
        if (requestDto == null) {
            throw new WorkerBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Validate non-empty worker Id.
        if ((requestDto.getWorkerId() == null)
                || requestDto.getWorkerId().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        // Validate positive adjustment amount.
        if (Double.isNaN(requestDto.getAdjustAmount())
                || Double.isInfinite(requestDto.getAdjustAmount())
                || (requestDto.getAdjustAmount() <= Constants.MIN_SALARY)) {
            throw new WorkerBusinessException(Message.ERROR_SALARY_POSITIVE);
        }

        // Locate worker in repository and fail if absent.
        trimmedId = requestDto.getWorkerId().trim();
        targetWorker = this.workerRepository.findWorkerById(trimmedId);

        if (targetWorker == null) {
            throw new WorkerBusinessException(Message.ERROR_WORKER_NOT_FOUND);
        }

        return targetWorker;
    }
}
