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
     * Khoi tao TaskService voi phu thuoc repository.
     */
    public TaskService(ITaskRepository newTaskRepository) {
        // Tiem repository de tach biet nghiep vu khoi tang luu tru.
        this.taskRepository = newTaskRepository;
    }

    /**
     * Kiem tra thu tu gio va trung lich, sau do luu cong viec moi.
     */
    @Override
    public int addTask(TaskRequestDTO requestDto) throws TaskBusinessException {
        int assignedId = 0;
        Task createdTask = null;

        // Dam bao gio bat dau du kien nho hon han gio ket thuc.
        if (requestDto.getPlanFrom() >= requestDto.getPlanTo()) {
            throw new TaskBusinessException(Message.ERROR_TIME_ORDER);
        }

        // Ngan trung lich cua cung nguoi phu trach trong cung mot ngay.
        if (this.hasScheduleConflict(
                requestDto.getAssignee(),
                requestDto.getTaskDate(),
                requestDto.getPlanFrom(),
                requestDto.getPlanTo()
        )) {
            throw new TaskBusinessException(Message.ERROR_OVERLAP);
        }

        // Sinh ma Id, tao thuc the va luu qua repository.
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
     * Xoa cong viec theo Id hoac nem TaskBusinessException neu khong tim thay.
     */
    @Override
    public void deleteTaskById(int targetId) throws TaskBusinessException {
        boolean isDeleted = false;

        // Gui yeu cau xoa xuong repository.
        isDeleted = this.taskRepository.deleteById(targetId);

        // Nem ngoai le nghiep vu khi khong co cong viec nao khop Id.
        if (!isDeleted) {
            throw new TaskBusinessException(Message.ERROR_NOT_FOUND);
        }
    }

    /**
     * Tra ve tat ca cong viec da anh xa sang TaskResponseDTO.
     */
    @Override
    public List<TaskResponseDTO> getAllTaskList() {
        List<Task> storedTaskList = this.taskRepository.findAllTaskList();
        List<TaskResponseDTO> responseList = new ArrayList<>();

        // Chuyen tung thuc the Task sang TaskResponseDTO de hien thi.
        for (Task currentTask : storedTaskList) {
            responseList.add(this.mapToResponseDto(currentTask));
        }

        return responseList;
    }

    /**
     * Kiem tra nguoi phu trach da co cong viec trung gio trong ngay hay chua.
     */
    private boolean hasScheduleConflict(String targetAssignee, LocalDate targetDate,
            double newStart, double newEnd) {
        List<Task> existingTaskList = this.taskRepository.findAllTaskList();
        boolean hasConflict = false;
        boolean isSameAssignee = false;
        boolean isSameDate = false;
        boolean isTimeOverlap = false;

        // So sanh lich moi voi tung cong viec da luu.
        for (Task currentTask : existingTaskList) {
            isSameAssignee = currentTask.getAssignee().equalsIgnoreCase(targetAssignee);
            isSameDate = currentTask.getTaskDate().equals(targetDate);
            isTimeOverlap = (newStart < currentTask.getPlanTo())
                    && (newEnd > currentTask.getPlanFrom());

            // Bao trung lich khi cung nguoi phu trach, cung ngay va chong gio.
            if (isSameAssignee && isSameDate && isTimeOverlap) {
                hasConflict = true;
                break;
            }
        }

        return hasConflict;
    }

    /**
     * Chuyen thuc the Task sang TaskResponseDTO cho tang view.
     */
    private TaskResponseDTO mapToResponseDto(Task sourceTask) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(
                Constants.DISPLAY_DATE_PATTERN
        );
        String formattedDate = "";

        // Dinh dang chuoi ngay truoc khi tao response DTO.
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
