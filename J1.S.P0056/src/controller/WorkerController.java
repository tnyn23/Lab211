package controller;

import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import java.util.List;
import service.WorkerService;
import view.WorkerView;

public class WorkerController {

    private final WorkerService workerService = new WorkerService();
    private final WorkerView workerView = new WorkerView();

    // Khoi tao WorkerController mac dinh
    public WorkerController() {
    }

    // Kiem tra kho rong ngay dau chuc nang
    public void checkEmpty() throws Exception {
        this.workerService.checkEmpty();
    }

    // Kiem tra trung ma Id ngay sau khi nhap Code
    public void checkDuplicate(String workerId) throws Exception {
        this.workerService.checkDuplicate(workerId);
    }

    // Kiem tra ma Id ton tai ngay sau khi nhap Code
    public void checkExists(String workerId) throws Exception {
        this.workerService.checkExists(workerId);
    }

    // Them nhan vien moi
    public void addWorker(WorkerRequestDTO workerRequest) throws Exception {
        this.workerService.addWorker(workerRequest);
    }

    // Tang hoac giam luong nhan vien
    public void adjustSalary(WorkerRequestDTO workerRequest) throws Exception {
        this.workerService.adjustSalary(workerRequest);
    }

    // Lay lich su luong va day sang View render 1 lan
    public void displaySalaryHistory() {
        List<SalaryHistoryResponseDTO> historyList =
                this.workerService.getSalaryHistory();

        this.workerView.setDataList(historyList);
        this.workerView.display();
    }
}
