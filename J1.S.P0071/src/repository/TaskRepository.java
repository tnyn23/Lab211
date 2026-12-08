package repository;

import java.util.ArrayList;
import java.util.List;
import model.Task;

public class TaskRepository implements ITaskRepository {

    private final List<Task> taskList = new ArrayList<>();
    private int lastId = 0;

    // Khoi tao kho luu tru TaskRepository
    public TaskRepository() {
    }

    // Tang bo dem de sinh ma Id moi khong bi trung khi da xoa
    @Override
    public int generateNextId() {
        this.lastId = (this.lastId + 1);
        return this.lastId;
    }

    // Them doi tuong Task moi vao taskList
    @Override
    public void save(Task task) {
        this.taskList.add(task);
    }

    // Xoa cong viec co ma Id trung khop
    @Override
    public boolean deleteById(int taskId) {
        return this.taskList.removeIf(item -> (item.getId() == taskId));
    }

    // Tra ve ban sao danh sach toan bo cong viec
    @Override
    public List<Task> findAll() {
        return new ArrayList<>(this.taskList);
    }
}
