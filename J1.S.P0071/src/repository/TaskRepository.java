package repository;

import java.util.ArrayList;
import java.util.List;
import model.Task;

public class TaskRepository implements ITaskRepository {

    private final List<Task> taskList = new ArrayList<>();
    private int lastAssignedId = 0;

    /**
     * Tang va tra ve ma Id cong viec duy nhat tiep theo.
     */
    @Override
    public int generateNextId() {
        // Tang bo dem don dieu de khong tai su dung ma Id da xoa.
        this.lastAssignedId = this.lastAssignedId + 1;
        return this.lastAssignedId;
    }

    /**
     * Them mot cong viec moi vao danh sach noi bo.
     */
    @Override
    public void saveTask(Task newTask) {
        // Luu cong viec vao danh sach cua repository.
        this.taskList.add(newTask);
    }

    /**
     * Tim kiem cong viec trong kho du lieu theo targetId.
     */
    @Override
    public Task findById(int targetId) {
        Task matchedTask = null;

        // Duyet qua danh sach cong viec de tim ma Id khop.
        for (Task currentTask : this.taskList) {

            // Dung ngay khi tim thay cong viec co ma Id trung khop.
            if (currentTask.getTaskId() == targetId) {
                matchedTask = currentTask;
                break;
            }
        }

        return matchedTask;
    }

    /**
     * Xoa cong viec co ma targetId neu ton tai.
     */
    @Override
    public boolean deleteById(int targetId) {
        Task existingTask = null;
        boolean isDeleted = false;

        // Tim cong viec truoc khi tien hanh xoa.
        existingTask = this.findById(targetId);

        // Xoa cong viec tim thay va ghi nhan ket qua.
        if (existingTask != null) {
            isDeleted = this.taskList.remove(existingTask);
        }

        return isDeleted;
    }

    /**
     * Tra ve ban sao bao ve cua danh sach cong viec dang luu.
     */
    @Override
    public List<Task> findAllTaskList() {
        // Tra ve ban sao de bao ve tinh dong goi cua danh sach noi bo.
        return new ArrayList<>(this.taskList);
    }
}
