package repository;

import java.util.List;
import model.Task;

public interface ITaskRepository {

    // Sinh ma Id tu tang duy nhat khong tai su dung
    int generateNextId();

    // Luu cong viec moi vao kho du lieu
    void save(Task task);

    // Xoa cong viec theo ma Id
    boolean deleteById(int taskId);

    // Lay danh sach toan bo cong viec
    List<Task> findAll();
}
