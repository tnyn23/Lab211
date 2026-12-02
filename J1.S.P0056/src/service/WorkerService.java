package service;

import constants.Constants;
import constants.Message;
import constants.SalaryStatus;
import dto.SalaryAdjustRequestDTO;
import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import exception.WorkerBusinessException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.SalaryHistory;
import model.Worker;
import repository.IWorkerRepository;

public class WorkerService implements IWorkerService {

    private final IWorkerRepository workerRepository;

    /**
     * Khoi tao WorkerService voi phu thuoc repository bat buoc.
     */
    public WorkerService(IWorkerRepository newWorkerRepository) {
        // Luu tham chieu repository duoc tiem vao.
        this.workerRepository = newWorkerRepository;
    }

    /**
     * Kiem tra cac rang buoc nghiep vu va luu doi tuong cong nhan moi.
     */
    @Override
    public void addWorker(WorkerRequestDTO requestDto)
            throws WorkerBusinessException {
        String trimmedId = "";
        String trimmedName = "";
        String trimmedLocation = "";
        Worker createdWorker = null;

        // Chan RequestDTO bi null.
        if (requestDto == null) {
            throw new WorkerBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Kiem tra Id cong nhan khong rong.
        if ((requestDto.getWorkerId() == null)
                || requestDto.getWorkerId().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        trimmedId = requestDto.getWorkerId().trim();

        // Tu choi trung Id cong nhan khong phan biet hoa thuong.
        if (this.workerRepository.existsById(trimmedId)) {
            throw new WorkerBusinessException(Message.ERROR_DUPLICATE_ID);
        }

        // Kiem tra ten cong nhan khong rong.
        if ((requestDto.getWorkerName() == null)
                || requestDto.getWorkerName().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        trimmedName = requestDto.getWorkerName().trim();

        // Kiem tra tuoi nam trong khoang [18, 50].
        if ((requestDto.getAge() < Constants.MIN_AGE)
                || (requestDto.getAge() > Constants.MAX_AGE)) {
            throw new WorkerBusinessException(Message.ERROR_INVALID_AGE);
        }

        // Kiem tra muc luong lon hon 0 va huu han.
        if (Double.isNaN(requestDto.getSalary())
                || Double.isInfinite(requestDto.getSalary())
                || (requestDto.getSalary() <= Constants.MIN_SALARY)) {
            throw new WorkerBusinessException(Message.ERROR_SALARY_POSITIVE);
        }

        // Kiem tra noi lam viec khong rong.
        if ((requestDto.getWorkLocation() == null)
                || requestDto.getWorkLocation().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        trimmedLocation = requestDto.getWorkLocation().trim();

        // Khoi tao va luu cong nhan da kiem tra hop le.
        createdWorker = new Worker(
                trimmedId,
                trimmedName,
                requestDto.getAge(),
                requestDto.getSalary(),
                trimmedLocation
        );
        this.workerRepository.saveWorker(createdWorker);
    }

    /**
     * Tang luong cong nhan muc tieu va them mot ban ghi lich su trang thai UP.
     */
    @Override
    public void increaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException {
        Worker targetWorker = null;
        double updatedSalary = 0.0;
        SalaryHistory historyRecord = null;

        // Kiem tra cac truong yeu cau va tim cong nhan muc tieu.
        targetWorker = this.validateAndFindWorker(requestDto);

        // Tinh muc luong moi sau khi tang va chan tran so thuc.
        updatedSalary = targetWorker.getSalary() + requestDto.getAdjustAmount();

        if (Double.isInfinite(updatedSalary)) {
            throw new WorkerBusinessException(Message.ERROR_SALARY_POSITIVE);
        }

        targetWorker.setSalary(updatedSalary);

        // Ghi nhan lich su tang luong UP voi ngay hien tai.
        historyRecord = new SalaryHistory(
                targetWorker.getWorkerId(),
                targetWorker.getWorkerName(),
                targetWorker.getAge(),
                updatedSalary,
                SalaryStatus.UP,
                LocalDate.now()
        );
        this.workerRepository.saveSalaryHistory(historyRecord);
    }

    /**
     * Giam luong cong nhan muc tieu neu muc luong con lai van lon hon 0.
     */
    @Override
    public void decreaseSalary(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException {
        Worker targetWorker = null;
        double updatedSalary = 0.0;
        SalaryHistory historyRecord = null;

        // Kiem tra cac truong yeu cau va tim cong nhan muc tieu.
        targetWorker = this.validateAndFindWorker(requestDto);

        // Dam bao viec giam luong khong lam muc luong ve 0 hoac am.
        updatedSalary = targetWorker.getSalary() - requestDto.getAdjustAmount();

        if (updatedSalary <= Constants.MIN_SALARY) {
            throw new WorkerBusinessException(Message.ERROR_INVALID_DOWN_AMOUNT);
        }

        // Ap dung muc luong moi va luu ban ghi lich su DOWN.
        targetWorker.setSalary(updatedSalary);
        historyRecord = new SalaryHistory(
                targetWorker.getWorkerId(),
                targetWorker.getWorkerName(),
                targetWorker.getAge(),
                updatedSalary,
                SalaryStatus.DOWN,
                LocalDate.now()
        );
        this.workerRepository.saveSalaryHistory(historyRecord);
    }

    /**
     * Tra ve lich su dieu chinh luong sap xep tang dan theo workerId.
     */
    @Override
    public List<SalaryHistoryResponseDTO> getSortedSalaryHistoryList() {
        List<SalaryHistory> historyList = this.workerRepository.findAllHistoryList();
        List<SalaryHistoryResponseDTO> responseList = new ArrayList<>();

        // Sap xep ban sao phong ve ma khong lam thay doi danh sach goc.
        Collections.sort(historyList);

        // Anh xa tung entity lich su sang ResponseDTO.
        for (SalaryHistory currentHistory : historyList) {
            SalaryHistoryResponseDTO currentDto = new SalaryHistoryResponseDTO(
                    currentHistory.getWorkerId(),
                    currentHistory.getWorkerName(),
                    currentHistory.getAge(),
                    currentHistory.getSalary(),
                    currentHistory.getStatus(),
                    currentHistory.getAdjustDate()
            );
            responseList.add(currentDto);
        }

        return responseList;
    }

    /**
     * Kiem tra yeu cau dieu chinh luong va tim doi tuong Worker tuong ung.
     */
    private Worker validateAndFindWorker(SalaryAdjustRequestDTO requestDto)
            throws WorkerBusinessException {
        String trimmedId = "";
        Worker targetWorker = null;

        // Chan yeu cau dieu chinh bi null.
        if (requestDto == null) {
            throw new WorkerBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Kiem tra Id cong nhan khong rong.
        if ((requestDto.getWorkerId() == null)
                || requestDto.getWorkerId().trim().isEmpty()) {
            throw new WorkerBusinessException(Message.ERROR_EMPTY);
        }

        // Kiem tra so tien dieu chinh phai duong va huu han.
        if (Double.isNaN(requestDto.getAdjustAmount())
                || Double.isInfinite(requestDto.getAdjustAmount())
                || (requestDto.getAdjustAmount() <= Constants.MIN_SALARY)) {
            throw new WorkerBusinessException(Message.ERROR_SALARY_POSITIVE);
        }

        // Tim cong nhan trong repository va bao loi neu khong ton tai.
        trimmedId = requestDto.getWorkerId().trim();
        targetWorker = this.workerRepository.findWorkerById(trimmedId);

        if (targetWorker == null) {
            throw new WorkerBusinessException(Message.ERROR_WORKER_NOT_FOUND);
        }

        return targetWorker;
    }
}
