package repository;

import dto.TaskRequestDTO;
import java.util.ArrayList;
import java.util.List;
import model.Task;

public class TaskRepository implements ITaskRepository {

    private final List<Task> taskList = new ArrayList<>();
    private int lastId = 0;

    // Khoi tao kho luu tru TaskRepository
    public TaskRepository() {
    }

    // Tao Task voi Id tu tang tu DTO va luu vao taskList
    @Override
    public void save(TaskRequestDTO dto) {
        int nextId = this.generateNextId();
        Task task = new Task(
                nextId,
                dto.getRequirementName(),
                dto.getTaskType(),
                dto.getDate(),
                dto.getPlanFrom(),
                dto.getPlanTo(),
                dto.getAssignee(),
                dto.getReviewer()
        );

        this.taskList.add(task);
    }

    // Kiem tra ma Id cong viec da ton tai trong taskList hay chua
    @Override
    public boolean existsById(int taskId) {
        // Duyet danh sach cong viec de tim phan tu khop Id
        for (Task item : this.taskList) {

            // Tra ve true ngay khi tim thay Id trung khop
            if (item.getId() == taskId) {
                return true;
            }
        }

        return false;
    }

    // Xoa cong viec co ma Id trung khop
    @Override
    public void deleteById(int taskId) {
        this.taskList.removeIf(item -> (item.getId() == taskId));
    }

    // Kiem tra kho taskList co dang rong khong
    @Override
    public boolean isEmpty() {
        return this.taskList.isEmpty();
    }

    // Tra ve ban sao danh sach toan bo cong viec
    @Override
    public List<Task> findAll() {
        return new ArrayList<>(this.taskList);
    }

    // Tang bo dem de sinh ma Id moi khong bi trung khi da xoa
    private int generateNextId() {
        this.lastId = (this.lastId + 1);

        return this.lastId;
    }
}
