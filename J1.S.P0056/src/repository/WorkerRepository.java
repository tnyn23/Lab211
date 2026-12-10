package repository;

import dto.WorkerRequestDTO;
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

    // Tao Worker tu DTO va luu vao workerMap theo khoa Id
    @Override
    public void save(WorkerRequestDTO dto) {
        Worker worker = new Worker(
                dto.getId(),
                dto.getName(),
                dto.getAge(),
                dto.getSalary(),
                dto.getLocation()
        );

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

    // Dung interface List de chua va tra ve danh sach Worker
    @Override
    public List<Worker> findAll() {
        List<Worker> workerList = new ArrayList<>(this.workerMap.values());

        return workerList;
    }
}
