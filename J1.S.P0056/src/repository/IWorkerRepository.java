package repository;

import java.util.List;
import model.Worker;

public interface IWorkerRepository {

    // Luu doi tuong Worker vao kho du lieu
    void save(Worker worker);

    // Tim Worker theo ma Id
    Worker findById(String workerId);

    // Kiem tra ma Id da ton tai hay chua
    boolean exists(String workerId);

    // Kiem tra kho du lieu co dang rong khong
    boolean isEmpty();

    // Lay danh sach tat ca Worker theo thu tu Id tang dan
    List<Worker> findAll();
}
