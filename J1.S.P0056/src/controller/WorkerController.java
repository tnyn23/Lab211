package controller;

import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import java.util.List;
import service.WorkerService;
import view.WorkerView;

public class WorkerController {

    private final WorkerService service = new WorkerService();
    private final WorkerView view = new WorkerView();

    // Khoi tao WorkerController mac dinh
    public WorkerController() {
    }

    // Them nhan vien moi
    public void addWorker(WorkerRequestDTO dto) throws Exception {
        this.service.addWorker(dto);
    }

    // Tang hoac giam luong nhan vien
    public void adjustSalary(WorkerRequestDTO dto) throws Exception {
        this.service.adjustSalary(dto);
    }

    // Lay lich su luong va day sang View render 1 lan
    public void displaySalaryHistory() {
        List<SalaryHistoryResponseDTO> historyList = this.service.getSalaryHistory();

        this.view.setDataList(historyList);
        this.view.display();
    }
}
