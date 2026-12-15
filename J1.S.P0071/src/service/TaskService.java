package service;

import constants.Constants;
import constants.Message;
import constants.TaskType;
import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import java.util.ArrayList;
import java.util.List;
import model.Task;
import repository.ITaskRepository;
import repository.TaskRepository;

public class TaskService {

    // Phu thuoc vao interface ITaskRepository (D trong SOLID)
    private final ITaskRepository taskRepository;

    // Khoi tao TaskService voi TaskRepository mac dinh
    public TaskService() {
        this.taskRepository = new TaskRepository();
    }

    // Kiem tra thu tu gio, trung lich va day DTO sang Repository tao moi
    public void addTask(TaskRequestDTO dto) throws Exception {
        // Bao loi neu gio bat dau lon hon hoac bang gio ket thuc
        if (dto.getPlanFrom() >= dto.getPlanTo()) {
            throw new Exception(Message.INVALID_TIME_ORDER);
        }

        // Bao loi neu nguoi thuc hien bi trung gio trong cung ngay
        if (this.isOverlapped(dto)) {
            throw new Exception(Message.OVERLAP_TASK);
        }

        this.taskRepository.save(dto);
    }

    // Kiem tra ton tai qua Repository va xoa cong viec theo Id
    public void deleteTask(TaskRequestDTO dto) throws Exception {
        // Bao loi neu kho cong viec dang trong
        if (this.taskRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_LIST);
        }

        // Bao loi neu khong tim thay Id can xoa trong kho
        if (!this.taskRepository.existsById(dto.getId())) {
            throw new Exception(Message.TASK_NOT_FOUND);
        }

        this.taskRepository.deleteById(dto.getId());
    }

    // Tinh thoi luong (planTo - planFrom) va chuyen sang ResponseDTO
    public List<TaskResponseDTO> getTaskList() {
        List<TaskResponseDTO> resultList = new ArrayList<>();
        List<Task> storedList = this.taskRepository.findAll();

        // Chuyen tung Task sang TaskResponseDTO kem duration
        for (Task item : storedList) {
            double duration = (item.getPlanTo() - item.getPlanFrom());

            resultList.add(new TaskResponseDTO(
                    item.getId(),
                    item.getRequirementName(),
                    this.formatTaskType(item.getTaskType()),
                    item.getDate(),
                    duration,
                    item.getAssignee(),
                    item.getReviewer()
            ));
        }

        return resultList;
    }

    // Chuyen hang so TaskType sang ten loai cong viec chuan de hien thi
    private String formatTaskType(TaskType taskType) {
        // Anh xa tung gia tri enum TaskType ve chuoi hien thi tu Constants
        switch (taskType) {
            case CODE:
                return Constants.TASK_TYPE_CODE;

            case TEST:
                return Constants.TASK_TYPE_TEST;

            case DESIGN:
                return Constants.TASK_TYPE_DESIGN;

            case REVIEW:
                return Constants.TASK_TYPE_REVIEW;

            default:
                return "";
        }
    }

    // Kiem tra trung lich cung Assignee trong cung ngay
    private boolean isOverlapped(TaskRequestDTO dto) {
        List<Task> storedList = this.taskRepository.findAll();

        // So sanh khung gio moi voi tung cong viec da luu
        for (Task item : storedList) {
            boolean sameAssignee = item.getAssignee().equalsIgnoreCase(dto.getAssignee());
            boolean sameDate = item.getDate().equals(dto.getDate());
            boolean timeOverlap = (dto.getPlanFrom() < item.getPlanTo())
                    && (dto.getPlanTo() > item.getPlanFrom());

            // Ket luan trung lich khi trung ca nguoi, ngay va khung gio
            if (sameAssignee && sameDate && timeOverlap) {
                return true;
            }
        }

        return false;
    }
}
