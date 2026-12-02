package service;

import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import exception.TaskBusinessException;
import java.util.List;

public interface ITaskService {

    /**
     * Validates business rules and adds a new task, returning its assigned Id.
     */
    int addTask(TaskRequestDTO requestDto) throws TaskBusinessException;

    /**
     * Deletes an existing task by Id or throws if not found.
     */
    void deleteTaskById(int targetId) throws TaskBusinessException;

    /**
     * Retrieves all stored tasks mapped to TaskResponseDTO objects.
     */
    List<TaskResponseDTO> getAllTaskList();
}
