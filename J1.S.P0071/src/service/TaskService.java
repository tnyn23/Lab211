package service;

import constants.Message;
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

    // Kiem tra thu tu gio, trung lich va luu cong viec moi
    public void addTask(TaskRequestDTO dto) throws Exception {
        int nextId = 0;

        // Bao loi neu gio bat dau lon hon hoac bang gio ket thuc
        if (dto.getPlanFrom() >= dto.getPlanTo()) {
            throw new Exception(Message.INVALID_TIME_ORDER);
        }

        // Bao loi neu nguoi thuc hien bi trung gio trong cung ngay
        if (this.isOverlapped(dto)) {
            throw new Exception(Message.OVERLAP_TASK);
        }

        nextId = this.taskRepository.generateNextId();
        this.taskRepository.save(new Task(
                nextId,
                dto.getRequirementName(),
                dto.getTaskType(),
                dto.getDate(),
                dto.getPlanFrom(),
                dto.getPlanTo(),
                dto.getAssignee(),
                dto.getReviewer()
        ));
    }

    // Xoa cong viec theo Id hoac bao loi neu khong ton tai
    public void deleteTask(TaskRequestDTO dto) throws Exception {
        boolean isDeleted = this.taskRepository.deleteById(dto.getId());

        // Bao loi neu khong tim thay Id can xoa
        if (!isDeleted) {
            throw new Exception(Message.TASK_NOT_FOUND);
        }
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
                    item.getTaskType().getTypeName(),
                    item.getDate(),
                    duration,
                    item.getAssignee(),
                    item.getReviewer()
            ));
        }

        return resultList;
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
