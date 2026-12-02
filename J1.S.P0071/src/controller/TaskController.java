package controller;

import constants.Message;
import dto.TaskDto;
import exception.TaskBusinessException;
import java.util.List;
import model.Task;
import service.ITaskService;
import view.TaskView;

public class TaskController {

    private final ITaskService taskService;
    private final TaskView taskView;

    /**
     * Constructs TaskController with service and view dependencies.
     */
    public TaskController(ITaskService newTaskService, TaskView newTaskView) {
        // Store injected service and view instances.
        this.taskService = newTaskService;
        this.taskView = newTaskView;
    }

    /**
     * Displays the main menu once via view.
     */
    public void showMainMenu() {
        // Set menu text via view attribute and render once.
        this.taskView.setDisplayContent(Message.MAIN_MENU);
        this.taskView.render();
    }

    /**
     * Processes adding a task and renders the outcome once.
     */
    public void handleAddTask(TaskDto inputDto) {
        StringBuilder outputBuilder = new StringBuilder();
        int createdTaskId = 0;

        // Invoke service to validate business rules and save task.
        try {
            createdTaskId = this.taskService.addTask(inputDto);
            outputBuilder.append(Message.SUCCESS_ADD);
            outputBuilder.append(createdTaskId);
        } catch (TaskBusinessException ex) {
            outputBuilder.append(ex.getMessage());
        }

        // Send result to view attribute and render exactly once.
        this.taskView.setDisplayContent(outputBuilder.toString());
        this.taskView.render();
    }

    /**
     * Processes deleting a task by Id and renders the outcome once.
     */
    public void handleDeleteTask(TaskDto inputDto) {
        String outputText = "";

        // Invoke service to delete task and capture result message.
        try {
            this.taskService.deleteTaskById(inputDto.getTaskId());
            outputText = Message.SUCCESS_DELETE;
        } catch (TaskBusinessException ex) {
            outputText = ex.getMessage();
        }

        // Send result to view attribute and render exactly once.
        this.taskView.setDisplayContent(outputText);
        this.taskView.render();
    }

    /**
     * Retrieves all tasks, builds table output, and renders once.
     */
    public void handleDisplayTasks() {
        List<Task> taskList = this.taskService.getAllTaskList();
        StringBuilder outputBuilder = new StringBuilder();

        // Build empty notice or formatted table rows using StringBuilder.
        if (taskList.isEmpty()) {
            outputBuilder.append(Message.INFO_EMPTY_LIST);
        } else {
            outputBuilder.append(Message.HEADER_LIST);

            for (Task currentTask : taskList) {
                outputBuilder.append("\n");
                outputBuilder.append(currentTask.toString());
            }
        }

        // Pass complete table text to view attribute and render once.
        this.taskView.setDisplayContent(outputBuilder.toString());
        this.taskView.render();
    }
}
