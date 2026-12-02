package controller;

import constants.Message;
import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import exception.TaskBusinessException;
import java.util.List;
import repository.TaskRepository;
import service.ITaskService;
import service.TaskService;
import view.TaskView;

public class TaskController {

    private final ITaskService taskService;
    private final TaskView taskView;

    /**
     * Constructs TaskController with default Repository, Service, and View.
     */
    public TaskController() {
        this(new TaskService(new TaskRepository()), new TaskView());
    }

    /**
     * Constructs TaskController with injected service and view dependencies.
     */
    public TaskController(ITaskService newTaskService, TaskView newTaskView) {
        // Store injected service and view instances.
        this.taskService = newTaskService;
        this.taskView = newTaskView;
    }

    /**
     * Processes adding a task and renders the outcome once.
     */
    public void handleAddTask(TaskRequestDTO requestDto) {
        StringBuilder outputBuilder = new StringBuilder();
        int createdTaskId = 0;

        // Invoke service to validate business rules and save task.
        try {
            createdTaskId = this.taskService.addTask(requestDto);
            outputBuilder.append(Message.SUCCESS_ADD);
            outputBuilder.append(createdTaskId);
        } catch (TaskBusinessException ex) {
            outputBuilder.append(ex.getMessage());
        }

        // Send result to view attributes and render exactly once.
        this.taskView.setTaskResponseList(null);
        this.taskView.setStatusMessage(outputBuilder.toString());
        this.taskView.render();
    }

    /**
     * Processes deleting a task by Id and renders the outcome once.
     */
    public void handleDeleteTask(TaskRequestDTO requestDto) {
        String outputText = "";

        // Invoke service to delete task and capture result message.
        try {
            this.taskService.deleteTaskById(requestDto.getTaskId());
            outputText = Message.SUCCESS_DELETE;
        } catch (TaskBusinessException ex) {
            outputText = ex.getMessage();
        }

        // Send result to view attributes and render exactly once.
        this.taskView.setTaskResponseList(null);
        this.taskView.setStatusMessage(outputText);
        this.taskView.render();
    }

    /**
     * Retrieves all task response DTOs and renders the table once.
     */
    public void handleDisplayTasks() {
        List<TaskResponseDTO> taskResponseList = this.taskService.getAllTaskList();

        // Pass task response list to view attributes and render once.
        this.taskView.setTaskResponseList(taskResponseList);
        this.taskView.setStatusMessage("");
        this.taskView.render();
    }
}
