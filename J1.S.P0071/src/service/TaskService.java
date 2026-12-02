package service;

import constants.Constants;
import constants.Message;
import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import exception.TaskBusinessException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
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
    public int addTask(TaskRequestDTO requestDto) throws TaskBusinessException {
        int assignedId = 0;
        Task createdTask = null;

        // Ensure planned start time is strictly before end time.
        if (requestDto.getPlanFrom() >= requestDto.getPlanTo()) {
            throw new TaskBusinessException(Message.ERROR_TIME_ORDER);
        }

        // Prevent overlapping schedule for the same assignee on the same day.
        if (this.hasScheduleConflict(
                requestDto.getAssignee(),
                requestDto.getTaskDate(),
                requestDto.getPlanFrom(),
                requestDto.getPlanTo()
        )) {
            throw new TaskBusinessException(Message.ERROR_OVERLAP);
        }

        // Generate Id, construct entity, and persist through repository.
        assignedId = this.taskRepository.generateNextId();
        createdTask = new Task(
                assignedId,
                requestDto.getRequirementName(),
                requestDto.getTaskType(),
                requestDto.getTaskDate(),
                requestDto.getPlanFrom(),
                requestDto.getPlanTo(),
                requestDto.getAssignee(),
                requestDto.getReviewer()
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
     * Returns all stored tasks mapped to TaskResponseDTO objects.
     */
    @Override
    public List<TaskResponseDTO> getAllTaskList() {
        List<Task> storedTaskList = this.taskRepository.findAllTaskList();
        List<TaskResponseDTO> responseList = new ArrayList<>();

        // Convert each Task entity to a display-ready TaskResponseDTO.
        for (Task currentTask : storedTaskList) {
            responseList.add(this.mapToResponseDto(currentTask));
        }

        return responseList;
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

            // Flag conflict when assignee, date, and interval all overlap.
            if (isSameAssignee && isSameDate && isTimeOverlap) {
                hasConflict = true;
                break;
            }
        }

        return hasConflict;
    }

    /**
     * Converts a Task model entity into a TaskResponseDTO for the view layer.
     */
    private TaskResponseDTO mapToResponseDto(Task sourceTask) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(
                Constants.DISPLAY_DATE_PATTERN
        );
        String formattedDate = "";

        // Format date string before constructing response DTO.
        formattedDate = sourceTask.getTaskDate().format(dateFormatter);

        return new TaskResponseDTO(
                sourceTask.getTaskId(),
                sourceTask.getRequirementName(),
                sourceTask.getTaskType().getTypeName(),
                formattedDate,
                sourceTask.calculateDuration(),
                sourceTask.getAssignee(),
                sourceTask.getReviewer()
        );
    }
}
