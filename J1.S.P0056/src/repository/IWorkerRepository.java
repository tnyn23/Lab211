package repository;

import java.util.List;
import model.SalaryHistory;
import model.Worker;

public interface IWorkerRepository {

    /**
     * Luu mot doi tuong Worker moi vao bo luu tru repository.
     */
    void saveWorker(Worker newWorker);

    /**
     * Tim Worker theo Id khong phan biet hoa thuong, tra ve null neu khong co.
     */
    Worker findWorkerById(String targetId);

    /**
     * Kiem tra Worker co Id da ton tai trong repository hay chua.
     */
    boolean existsById(String targetId);

    /**
     * Luu mot ban ghi lich su dieu chinh SalaryHistory vao repository.
     */
    void saveSalaryHistory(SalaryHistory newHistory);

    /**
     * Tra ve ban sao phong ve cua tat ca ban ghi SalaryHistory da luu.
     */
    List<SalaryHistory> findAllHistoryList();
}
