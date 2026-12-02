package repository;

import java.util.List;
import model.Task;

public interface ITaskRepository {

    /**
     * Generates the next unique sequential task Id.
     */
    int generateNextId();

    /**
     * Saves a new task into the repository.
     */
    void saveTask(Task newTask);

    /**
     * Finds a task by its unique Id, or returns null if absent.
     */
    Task findById(int targetId);

    /**
     * Deletes a task by its unique Id and returns whether deletion succeeded.
     */
    boolean deleteById(int targetId);

    /**
     * Returns a copy of all stored tasks.
     */
    List<Task> findAllTaskList();
}
