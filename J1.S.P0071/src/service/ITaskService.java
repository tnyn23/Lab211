package service;

import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import exception.TaskBusinessException;
import java.util.List;

public interface ITaskService {

    /**
     * Kiem tra nghiep vu va them cong viec moi, tra ve ma Id duoc cap.
     */
    int addTask(TaskRequestDTO requestDto) throws TaskBusinessException;

    /**
     * Xoa cong viec hien co theo Id hoac nem ngoai le neu khong tim thay.
     */
    void deleteTaskById(int targetId) throws TaskBusinessException;

    /**
     * Lay tat ca cong viec da anh xa sang danh sach TaskResponseDTO.
     */
    List<TaskResponseDTO> getAllTaskList();
}
