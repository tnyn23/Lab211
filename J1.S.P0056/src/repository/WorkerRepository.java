package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import model.Worker;

public class WorkerRepository implements IWorkerRepository {

    // TreeMap tu dong sap xep va khong phan biet hoa thuong theo Id
    private final Map<String, Worker> workerMap =
            new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    // Khoi tao kho luu tru WorkerRepository
    public WorkerRepository() {
    }

    // Luu Worker vao workerMap theo khoa Id
    @Override
    public void save(Worker worker) {
        this.workerMap.put(worker.getId(), worker);
    }

    // Tim va tra ve Worker theo Id
    @Override
    public Worker findById(String workerId) {
        return this.workerMap.get(workerId);
    }

    // Kiem tra Id da ton tai trong workerMap hay chua
    @Override
    public boolean exists(String workerId) {
        return this.workerMap.containsKey(workerId);
    }

    // Kiem tra workerMap co dang trong khong
    @Override
    public boolean isEmpty() {
        return this.workerMap.isEmpty();
    }

    // Tra ve danh sach Worker da duoc TreeMap sap xep theo Id
    @Override
    public List<Worker> findAll() {
        return new ArrayList<>(this.workerMap.values());
    }
}
