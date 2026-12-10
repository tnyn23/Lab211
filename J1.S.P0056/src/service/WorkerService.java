package service;

import constants.Constants;
import constants.Message;
import constants.SalaryStatus;
import dto.SalaryHistoryResponseDTO;
import dto.WorkerRequestDTO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.SalaryHistory;
import model.Worker;
import repository.IWorkerRepository;
import repository.WorkerRepository;

public class WorkerService {

    // Phu thuoc vao interface IWorkerRepository (D trong SOLID)
    private final IWorkerRepository workerRepository;

    // Khoi tao WorkerService voi WorkerRepository mac dinh
    public WorkerService() {
        this.workerRepository = new WorkerRepository();
    }

    // Kiem tra trung ma va day DTO sang repository xu ly
    public void addWorker(WorkerRequestDTO dto) throws Exception {
        // Bao loi neu ma Id da ton tai trong kho
        if (this.workerRepository.exists(dto.getId())) {
            throw new Exception(Message.DUPLICATE);
        }

        this.workerRepository.save(dto);
    }

    // Xu ly chung cho ca tang luong (UP) va giam luong (DOWN)
    public void adjustSalary(WorkerRequestDTO dto) throws Exception {
        Worker worker = null;
        double newSalary = 0.0;

        // Bao loi neu kho du lieu dang trong
        if (this.workerRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        worker = this.workerRepository.findById(dto.getId());

        // Bao loi neu khong tim thay nhan vien theo Id
        if (worker == null) {
            throw new Exception(Message.WORKER_NULL);
        }

        // Tinh luong moi dua theo trang thai UP hoac DOWN
        if (dto.getStatus() == SalaryStatus.UP) {
            newSalary = (worker.getSalary() + dto.getSalary());
        } else {
            // Tru luong khi o che do giam luong
            newSalary = (worker.getSalary() - dto.getSalary());

            // Bao loi neu luong sau khi giam nho hon hoac bang 0
            if (newSalary <= Constants.MIN_SALARY) {
                throw new Exception(Message.INVALID_DECREASE);
            }
        }

        worker.setSalary(newSalary);
        worker.addHistory(
                new SalaryHistory(newSalary, dto.getStatus(), LocalDate.now())
        );
    }

    // Chuyen toan bo lich su luong sang danh sach ResponseDTO
    public List<SalaryHistoryResponseDTO> getSalaryHistory() throws Exception {
        List<SalaryHistoryResponseDTO> resultList = new ArrayList<>();
        List<Worker> workerList = null;

        // Bao loi neu kho du lieu dang trong
        if (this.workerRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        workerList = this.workerRepository.findAll();

        // Duyet tung Worker theo thu tu Id tang dan tu TreeMap
        for (Worker worker : workerList) {
            List<SalaryHistory> historyList = worker.getHistoryList();

            // Gom tung ban ghi lich su cua Worker vao danh sach ket qua
            for (SalaryHistory history : historyList) {
                resultList.add(new SalaryHistoryResponseDTO(
                        worker.getId(),
                        worker.getName(),
                        worker.getAge(),
                        history.getSalaryAfter(),
                        history.getStatus().name(),
                        history.getDate()
                ));
            }
        }

        return resultList;
    }
}
