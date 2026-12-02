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
     * Khoi tao WorkerController voi repository, service va view mac dinh.
     */
    public WorkerController() {
        IWorkerRepository defaultRepository = new WorkerRepository();

        // Noi cac tang MVC mac dinh ben trong de Main chi phu thuoc Controller.
        this.workerService = new WorkerService(defaultRepository);
        this.workerView = new WorkerView();
    }

    /**
     * Khoi tao WorkerController voi service va view truyen tu ben ngoai.
     */
    public WorkerController(
            IWorkerService newWorkerService,
            WorkerView newWorkerView
    ) {
        // Luu cac phu thuoc duoc tiem de de kiem thu va tach biet tang.
        this.workerService = newWorkerService;
        this.workerView = newWorkerView;
    }

    /**
     * Xu ly them cong nhan moi va hien thi ket qua mot lan.
     */
    public void handleAddWorker(WorkerRequestDTO requestDto) {
        String resultMessage = "";

        // Goi service de kiem tra hop le va luu cong nhan.
        try {
            this.workerService.addWorker(requestDto);
            resultMessage = Message.SUCCESS_ADD_WORKER;
        } catch (WorkerBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Truyen thong bao ket qua sang view va hien thi mot lan.
        this.workerView.setMessage(resultMessage);
        this.workerView.render();
    }

    /**
     * Xu ly tang luong cho cong nhan va hien thi ket qua mot lan.
     */
    public void handleIncreaseSalary(SalaryAdjustRequestDTO requestDto) {
        String resultMessage = "";

        // Goi service de tang luong va ghi nhan lich su.
        try {
            this.workerService.increaseSalary(requestDto);
            resultMessage = Message.SUCCESS_UP_SALARY;
        } catch (WorkerBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Truyen thong bao ket qua sang view va hien thi mot lan.
        this.workerView.setMessage(resultMessage);
        this.workerView.render();
    }

    /**
     * Xu ly giam luong cho cong nhan va hien thi ket qua mot lan.
     */
    public void handleDecreaseSalary(SalaryAdjustRequestDTO requestDto) {
        String resultMessage = "";

        // Goi service de giam luong va ghi nhan lich su.
        try {
            this.workerService.decreaseSalary(requestDto);
            resultMessage = Message.SUCCESS_DOWN_SALARY;
        } catch (WorkerBusinessException ex) {
            resultMessage = ex.getMessage();
        }

        // Truyen thong bao ket qua sang view va hien thi mot lan.
        this.workerView.setMessage(resultMessage);
        this.workerView.render();
    }

    /**
     * Xu ly hien thi lich su dieu chinh luong da sap xep mot lan.
     */
    public void handleDisplaySalaryHistory() {
        List<SalaryHistoryResponseDTO> historyList =
                this.workerService.getSortedSalaryHistoryList();

        // Truyen danh sach ResponseDTO da sap xep sang view va hien thi mot lan.
        this.workerView.setHistoryList(historyList);
        this.workerView.render();
    }
}
