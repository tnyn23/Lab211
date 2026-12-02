package repository;

import java.util.List;
import model.Task;

public interface ITaskRepository {

    /**
     * Sinh ma Id cong viec tiep theo tang dan va duy nhat.
     */
    int generateNextId();

    /**
     * Luu mot cong viec moi vao kho du lieu.
     */
    void saveTask(Task newTask);

    /**
     * Tim cong viec theo ma Id, tra ve null neu khong ton tai.
     */
    Task findById(int targetId);

    /**
     * Xoa cong viec theo ma Id va tra ve ket qua xoa thanh cong hay khong.
     */
    boolean deleteById(int targetId);

    /**
     * Tra ve ban sao danh sach tat ca cong viec dang luu tru.
     */
    List<Task> findAllTaskList();
}
