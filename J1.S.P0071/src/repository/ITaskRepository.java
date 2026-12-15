package repository;

import dto.TaskRequestDTO;
import java.util.List;
import model.Task;

public interface ITaskRepository {

    // Tao Task tu DTO va luu vao kho du lieu
    void save(TaskRequestDTO dto);

    // Kiem tra ma Id cong viec da ton tai trong kho hay chua
    boolean existsById(int taskId);

    // Xoa cong viec theo ma Id
    void deleteById(int taskId);

    // Kiem tra kho du lieu co dang trong khong
    boolean isEmpty();

    // Lay danh sach toan bo cong viec
    List<Task> findAll();
}
