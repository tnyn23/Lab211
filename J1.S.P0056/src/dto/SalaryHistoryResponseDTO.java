package dto;

import constants.SalaryStatus;
import java.time.LocalDate;

public class SalaryHistoryResponseDTO {

    private String workerId = "";
    private String workerName = "";
    private int age = 0;
    private double salary = 0.0;
    private SalaryStatus status = SalaryStatus.UP;
    private LocalDate adjustDate = null;

    /**
     * Khoi tao SalaryHistoryResponseDTO voi day du thuoc tinh hien thi.
     */
    public SalaryHistoryResponseDTO(
            String newWorkerId,
            String newWorkerName,
            int newAge,
            double newSalary,
            SalaryStatus newStatus,
            LocalDate newAdjustDate
    ) {
        // Gan cac truong phan hoi tu tham so constructor.
        this.workerId = newWorkerId;
        this.workerName = newWorkerName;
        this.age = newAge;
        this.salary = newSalary;
        this.status = newStatus;
        this.adjustDate = newAdjustDate;
    }

    /**
     * Tra ve Id cong nhan.
     */
    public String getWorkerId() {
        // Tra ve Id cong nhan da luu.
        return this.workerId;
    }

    /**
     * Cap nhat Id cong nhan.
     */
    public void setWorkerId(String newWorkerId) {
        // Gan Id cong nhan moi.
        this.workerId = newWorkerId;
    }

    /**
     * Tra ve ten cong nhan.
     */
    public String getWorkerName() {
        // Tra ve ten cong nhan da luu.
        return this.workerName;
    }

    /**
     * Cap nhat ten cong nhan.
     */
    public void setWorkerName(String newWorkerName) {
        // Gan ten cong nhan moi.
        this.workerName = newWorkerName;
    }

    /**
     * Tra ve tuoi cong nhan.
     */
    public int getAge() {
        // Tra ve tuoi cong nhan da luu.
        return this.age;
    }

    /**
     * Cap nhat tuoi cong nhan.
     */
    public void setAge(int newAge) {
        // Gan tuoi cong nhan moi.
        this.age = newAge;
    }

    /**
     * Tra ve muc luong sau dieu chinh.
     */
    public double getSalary() {
        // Tra ve muc luong da luu.
        return this.salary;
    }

    /**
     * Cap nhat muc luong sau dieu chinh.
     */
    public void setSalary(double newSalary) {
        // Gan muc luong moi.
        this.salary = newSalary;
    }

    /**
     * Tra ve trang thai tang hoac giam luong.
     */
    public SalaryStatus getStatus() {
        // Tra ve trang thai luong da luu.
        return this.status;
    }

    /**
     * Cap nhat trang thai tang hoac giam luong.
     */
    public void setStatus(SalaryStatus newStatus) {
        // Gan trang thai luong moi.
        this.status = newStatus;
    }

    /**
     * Tra ve ngay dieu chinh luong.
     */
    public LocalDate getAdjustDate() {
        // Tra ve ngay dieu chinh da luu.
        return this.adjustDate;
    }

    /**
     * Cap nhat ngay dieu chinh luong.
     */
    public void setAdjustDate(LocalDate newAdjustDate) {
        // Gan ngay dieu chinh moi.
        this.adjustDate = newAdjustDate;
    }
}
