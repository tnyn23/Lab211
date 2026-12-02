package repository;

import java.util.ArrayList;
import java.util.List;
import model.SalaryHistory;
import model.Worker;

public class WorkerRepository implements IWorkerRepository {

    private final List<Worker> workerList = new ArrayList<>();
    private final List<SalaryHistory> historyList = new ArrayList<>();

    /**
     * Luu mot doi tuong Worker moi vao danh sach cong nhan trong bo nho.
     */
    @Override
    public void saveWorker(Worker newWorker) {
        // Luu doi tuong cong nhan khi khac null.
        if (newWorker != null) {
            this.workerList.add(newWorker);
        }
    }

    /**
     * Tim kiem Worker khop targetId khong phan biet hoa thuong.
     */
    @Override
    public Worker findWorkerById(String targetId) {
        Worker foundWorker = null;

        // Tra ve null ngay khi targetId bi thieu.
        if (targetId == null) {
            return foundWorker;
        }

        // Duyet danh sach cong nhan de tim Id khop khong phan biet hoa thuong.
        for (Worker currentWorker : this.workerList) {
            if (currentWorker.getWorkerId().equalsIgnoreCase(targetId)) {
                foundWorker = currentWorker;
                break;
            }
        }

        return foundWorker;
    }

    /**
     * Kiem tra co Worker nao luu tru khop Id voi targetId hay khong.
     */
    @Override
    public boolean existsById(String targetId) {
        Worker matchedWorker = this.findWorkerById(targetId);

        // Tra ve true khi tim thay cong nhan trung khop.
        return matchedWorker != null;
    }

    /**
     * Them mot ban ghi SalaryHistory vao cuoi danh sach lich su trong bo nho.
     */
    @Override
    public void saveSalaryHistory(SalaryHistory newHistory) {
        // Luu ban ghi lich su luong khi khac null.
        if (newHistory != null) {
            this.historyList.add(newHistory);
        }
    }

    /**
     * Tra ve ban sao phong ve cua tat ca ban ghi SalaryHistory.
     */
    @Override
    public List<SalaryHistory> findAllHistoryList() {
        // Tra ve ban sao moi de ben goi khong sua doi bo luu tru noi bo.
        return new ArrayList<>(this.historyList);
    }
}
