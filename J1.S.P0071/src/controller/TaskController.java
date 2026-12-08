package controller;

import constants.Message;
import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import java.util.List;
import service.TaskService;
import view.TaskView;

public class TaskController {

    private final TaskService service = new TaskService();
    private final TaskView view = new TaskView();

    // Khoi tao TaskController mac dinh
    public TaskController() {
    }

    // Them cong viec moi va bao thanh cong qua View
    public void addTask(TaskRequestDTO dto) throws Exception {
        this.service.addTask(dto);
        this.view.setMessage(Message.ADD_SUCCESS);
        this.view.display();
    }

    // Xoa cong viec theo Id va bao thanh cong qua View
    public void deleteTask(TaskRequestDTO dto) throws Exception {
        this.service.deleteTask(dto);
        this.view.setMessage(Message.DELETE_SUCCESS);
        this.view.display();
    }

    // Hien thi danh sach cong viec qua View 1 lan
    public void displayTasks() {
        List<TaskResponseDTO> taskList = this.service.getTaskList();

        this.view.setDataList(taskList);
        this.view.display();
    }
}
