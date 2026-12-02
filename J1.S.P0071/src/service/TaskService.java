package service;

import constants.Message;
import dto.TaskDto;
import exception.TaskBusinessException;
import java.time.LocalDate;
import java.util.List;
import model.Task;
import repository.ITaskRepository;

public class TaskService implements ITaskService {

    private final ITaskRepository taskRepository;

    /**
     * Constructs TaskService with a repository dependency.
     */
    public TaskService(ITaskRepository newTaskRepository) {
        // Inject repository to decouple business logic from storage.
        this.taskRepository = newTaskRepository;
    }

    /**
     * Checks time order and schedule overlap, then persists the new task.
     */
    @Override
    public int addTask(TaskDto inputDto) throws TaskBusinessException {
        int assignedId = 0;
        Task createdTask = null;

        // Ensure planned start time is strictly before end time.
        if (inputDto.getPlanFrom() >= inputDto.getPlanTo()) {
            throw new TaskBusinessException(Message.ERROR_TIME_ORDER);
        }

        // Prevent overlapping schedule for the same assignee on the same day.
        if (this.hasScheduleConflict(
                inputDto.getAssignee(),
                inputDto.getTaskDate(),
                inputDto.getPlanFrom(),
                inputDto.getPlanTo()
        )) {
            throw new TaskBusinessException(Message.ERROR_OVERLAP);
        }

        // Generate Id, construct entity, and persist through repository.
        assignedId = this.taskRepository.generateNextId();
        createdTask = new Task(
                assignedId,
                inputDto.getRequirementName(),
                inputDto.getTaskType(),
                inputDto.getTaskDate(),
                inputDto.getPlanFrom(),
                inputDto.getPlanTo(),
                inputDto.getAssignee(),
                inputDto.getReviewer()
        );
        this.taskRepository.saveTask(createdTask);

        return assignedId;
    }

    /**
     * Deletes a task by Id or throws TaskBusinessException when absent.
     */
    @Override
    public void deleteTaskById(int targetId) throws TaskBusinessException {
        boolean isDeleted = false;

        // Request deletion from repository.
        isDeleted = this.taskRepository.deleteById(targetId);

        // Throw business exception when no task matches the given Id.
        if (!isDeleted) {
            throw new TaskBusinessException(Message.ERROR_NOT_FOUND);
        }
    }

    /**
     * Returns all tasks stored in the repository.
     */
    @Override
    public List<Task> getAllTaskList() {
        // Delegate retrieval to repository.
        return this.taskRepository.findAllTaskList();
    }

    /**
     * Checks whether the assignee already has an overlapping task on the date.
     */
    private boolean hasScheduleConflict(String targetAssignee, LocalDate targetDate,
            double newStart, double newEnd) {
        List<Task> existingTaskList = this.taskRepository.findAllTaskList();
        boolean hasConflict = false;
        boolean isSameAssignee = false;
        boolean isSameDate = false;
        boolean isTimeOverlap = false;

        // Compare new schedule against every existing task.
        for (Task currentTask : existingTaskList) {
            isSameAssignee = currentTask.getAssignee().equalsIgnoreCase(targetAssignee);
            isSameDate = currentTask.getTaskDate().equals(targetDate);
            isTimeOverlap = (newStart < currentTask.getPlanTo())
                    && (newEnd > currentTask.getPlanFrom());

            if (isSameAssignee && isSameDate && isTimeOverlap) {
                hasConflict = true;
                break;
            }
        }

        return hasConflict;
    }
}
