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
     * Khoi tao TaskController voi Repository, Service va View mac dinh.
     */
    public TaskController() {
        this(new TaskService(new TaskRepository()), new TaskView());
    }

    /**
     * Khoi tao TaskController voi service va view duoc truyen vao.
     */
    public TaskController(ITaskService newTaskService, TaskView newTaskView) {
        // Luu cac phu thuoc service va view duoc tiem vao.
        this.taskService = newTaskService;
        this.taskView = newTaskView;
    }

    /**
     * Xu ly them cong viec moi va hien thi ket qua mot lan.
     */
    public void handleAddTask(TaskRequestDTO requestDto) {
        StringBuilder outputBuilder = new StringBuilder();
        int createdTaskId = 0;

        // Goi service kiem tra nghiep vu va luu cong viec moi.
        try {
            createdTaskId = this.taskService.addTask(requestDto);
            outputBuilder.append(Message.SUCCESS_ADD);
            outputBuilder.append(createdTaskId);
        } catch (TaskBusinessException ex) {
            outputBuilder.append(ex.getMessage());
        }

        // Truyen ket qua qua thuoc tinh cua view va hien thi mot lan.
        this.taskView.setTaskResponseList(null);
        this.taskView.setStatusMessage(outputBuilder.toString());
        this.taskView.render();
    }

    /**
     * Xu ly xoa cong viec theo Id va hien thi ket qua mot lan.
     */
    public void handleDeleteTask(TaskRequestDTO requestDto) {
        String outputText = "";

        // Goi service xoa cong viec va ghi nhan thong bao ket qua.
        try {
            this.taskService.deleteTaskById(requestDto.getTaskId());
            outputText = Message.SUCCESS_DELETE;
        } catch (TaskBusinessException ex) {
            outputText = ex.getMessage();
        }

        // Truyen ket qua qua thuoc tinh cua view va hien thi mot lan.
        this.taskView.setTaskResponseList(null);
        this.taskView.setStatusMessage(outputText);
        this.taskView.render();
    }

    /**
     * Lay tat ca DTO cong viec va hien thi bang danh sach mot lan.
     */
    public void handleDisplayTasks() {
        List<TaskResponseDTO> taskResponseList = this.taskService.getAllTaskList();

        // Truyen danh sach DTO cho view va hien thi mot lan.
        this.taskView.setTaskResponseList(taskResponseList);
        this.taskView.setStatusMessage("");
        this.taskView.render();
    }
}
