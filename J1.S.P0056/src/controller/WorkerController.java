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

    // Them nhan vien moi
    public void addWorker(WorkerRequestDTO workerRequest) throws Exception {
        this.workerService.addWorker(workerRequest);
    }

    // Tang hoac giam luong nhan vien
    public void adjustSalary(WorkerRequestDTO workerRequest) throws Exception {
        this.workerService.adjustSalary(workerRequest);
    }

    // Lay lich su luong va day sang View render 1 lan
    public void displaySalaryHistory() throws Exception {
        List<SalaryHistoryResponseDTO> historyList
                = this.workerService.getSalaryHistory();

        this.workerView.setDataList(historyList);
        this.workerView.display();
    }
}
