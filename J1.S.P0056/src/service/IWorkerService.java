package service;

import dto.SalaryAdjustRequestDTO;
import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import exception.WorkerBusinessException;
import java.util.List;

public interface IWorkerService {

    /**
     * Kiem tra quy tac nghiep vu va them cong nhan moi.
     */
    void addWorker(WorkerRequestDTO requestDto) throws WorkerBusinessException;

    /**
     * Tang luong cho cong nhan va ghi nhan ban ghi lich su trang thai UP.
     */
    void increaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException;

    /**
     * Giam luong cong nhan nhung van giu muc luong duong va ghi lich su DOWN.
     */
    void decreaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException;

    /**
     * Tra ve tat ca ban ghi dieu chinh luong sap xep tang dan theo workerId.
     */
    List<SalaryHistoryResponseDTO> getSortedSalaryHistoryList();
}
