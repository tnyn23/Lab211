package repository;

import java.util.ArrayList;
import java.util.List;
import model.Task;

public class TaskRepository implements ITaskRepository {

    private final List<Task> taskList = new ArrayList<>();
    private int lastAssignedId = 0;

    /**
     * Increments and returns the next unique task Id.
     */
    @Override
    public int generateNextId() {
        // Increment monotonic counter so deleted Ids are never reused.
        this.lastAssignedId = this.lastAssignedId + 1;
        return this.lastAssignedId;
    }

    /**
     * Appends a new task to the internal task list.
     */
    @Override
    public void saveTask(Task newTask) {
        // Store task inside repository list.
        this.taskList.add(newTask);
    }

    /**
     * Searches the repository for a task matching targetId.
     */
    @Override
    public Task findById(int targetId) {
        Task matchedTask = null;

        // Iterate through stored tasks to locate matching Id.
        for (Task currentTask : this.taskList) {

            // Stop as soon as the task with matching Id is found.
            if (currentTask.getTaskId() == targetId) {
                matchedTask = currentTask;
                break;
            }
        }

        return matchedTask;
    }

    /**
     * Removes the task matching targetId if it exists.
     */
    @Override
    public boolean deleteById(int targetId) {
        Task existingTask = null;
        boolean isDeleted = false;

        // Locate task before attempting removal.
        existingTask = this.findById(targetId);

        // Remove located task and record deletion result.
        if (existingTask != null) {
            isDeleted = this.taskList.remove(existingTask);
        }

        return isDeleted;
    }

    /**
     * Returns a defensive copy of the stored task list.
     */
    @Override
    public List<Task> findAllTaskList() {
        // Return a copy to protect internal list encapsulation.
        return new ArrayList<>(this.taskList);
    }
}
