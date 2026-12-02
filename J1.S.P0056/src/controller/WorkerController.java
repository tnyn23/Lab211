package controller;

import constants.Message;
import dto.SalaryAdjustRequestDTO;
import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import exception.WorkerBusinessException;
import java.util.List;
import repository.IWorkerRepository;
import repository.WorkerRepository;
import service.IWorkerService;
import service.WorkerService;
import view.WorkerView;

public class WorkerController {

    private final IWorkerService workerService;
    private final WorkerView workerView;

    /**
     * Constructs WorkerController with default repository, service, and view.
     */
    public WorkerController() {
        IWorkerRepository defaultRepository = new WorkerRepository();

        // Wire default MVC layers internally so Main only depends on Controller.
        this.workerService = new WorkerService(defaultRepository);
        this.workerView = new WorkerView();
    }

    /**
     * Constructs WorkerController with injected service and view dependencies.
     */
    public WorkerController(
            IWorkerService newWorkerService,
            WorkerView newWorkerView
    ) {
        // Store injected dependencies for testability and decoupling.
        this.workerService = newWorkerService;
        this.workerView = newWorkerView;
    }

    /**
     * Handles adding a new worker and renders the outcome once.
     */
    public void handleAddWorker(WorkerRequestDTO requestDto) {
        String resultMessage = "";

        // Invoke service to validate and store worker.
        try {
            this.workerService.addWorker(requestDto);
            resultMessage = Message.SUCCESS_ADD_WORKER;
        } catch (WorkerBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Pass outcome message to view and render once.
        this.workerView.setMessage(resultMessage);
        this.workerView.render();
    }

    /**
     * Handles increasing a worker salary and renders the outcome once.
     */
    public void handleIncreaseSalary(SalaryAdjustRequestDTO requestDto) {
        String resultMessage = "";

        // Invoke service to raise salary and record history.
        try {
            this.workerService.increaseSalary(requestDto);
            resultMessage = Message.SUCCESS_UP_SALARY;
        } catch (WorkerBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Pass outcome message to view and render once.
        this.workerView.setMessage(resultMessage);
        this.workerView.render();
    }

    /**
     * Handles decreasing a worker salary and renders the outcome once.
     */
    public void handleDecreaseSalary(SalaryAdjustRequestDTO requestDto) {
        String resultMessage = "";

        // Invoke service to lower salary and record history.
        try {
            this.workerService.decreaseSalary(requestDto);
            resultMessage = Message.SUCCESS_DOWN_SALARY;
        } catch (WorkerBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Pass outcome message to view and render once.
        this.workerView.setMessage(resultMessage);
        this.workerView.render();
    }

    /**
     * Handles displaying sorted salary history and renders once.
     */
    public void handleDisplaySalaryHistory() {
        List<SalaryHistoryResponseDTO> historyList =
                this.workerService.getSortedSalaryHistoryList();

        // Pass sorted ResponseDTO list to view and render once.
        this.workerView.setHistoryList(historyList);
        this.workerView.render();
    }
}
