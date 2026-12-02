package service;

import dto.TaskDto;
import exception.TaskBusinessException;
import java.util.List;
import model.Task;

public interface ITaskService {

    /**
     * Validates business rules and adds a new task, returning its assigned Id.
     */
    int addTask(TaskDto inputDto) throws TaskBusinessException;

    /**
     * Deletes an existing task by Id or throws if not found.
     */
    void deleteTaskById(int targetId) throws TaskBusinessException;

    /**
     * Retrieves all stored tasks from the repository.
     */
    List<Task> getAllTaskList();
}
