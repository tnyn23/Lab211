package model;

import constants.SalaryStatus;
import java.time.LocalDate;

public class SalaryHistory implements Comparable<SalaryHistory> {

    private String workerId = "";
    private String workerName = "";
    private int age = 0;
    private double salary = 0.0;
    private SalaryStatus status = SalaryStatus.UP;
    private LocalDate adjustDate = null;

    /**
     * Khoi tao ban ghi SalaryHistory voi day du thuoc tinh bat buoc.
     */
    public SalaryHistory(
            String newWorkerId,
            String newWorkerName,
            int newAge,
            double newSalary,
            SalaryStatus newStatus,
            LocalDate newAdjustDate
    ) {
        // Gan toan bo cac truong luu vet tu tham so constructor.
        this.workerId = newWorkerId;
        this.workerName = newWorkerName;
        this.age = newAge;
        this.salary = newSalary;
        this.status = newStatus;
        this.adjustDate = newAdjustDate;
    }

    /**
     * Tra ve Id cong nhan cua ban ghi lich su.
     */
    public String getWorkerId() {
        // Tra ve Id cong nhan da luu.
        return this.workerId;
    }

    /**
     * Cap nhat Id cong nhan cua ban ghi lich su.
     */
    public void setWorkerId(String newWorkerId) {
        // Gan Id cong nhan moi.
        this.workerId = newWorkerId;
    }

    /**
     * Tra ve ten cong nhan cua ban ghi lich su.
     */
    public String getWorkerName() {
        // Tra ve ten cong nhan da luu.
        return this.workerName;
    }

    /**
     * Cap nhat ten cong nhan cua ban ghi lich su.
     */
    public void setWorkerName(String newWorkerName) {
        // Gan ten cong nhan moi.
        this.workerName = newWorkerName;
    }

    /**
     * Tra ve tuoi cong nhan tai thoi diem dieu chinh.
     */
    public int getAge() {
        // Tra ve tuoi cong nhan da luu.
        return this.age;
    }

    /**
     * Cap nhat tuoi cong nhan tai thoi diem dieu chinh.
     */
    public void setAge(int newAge) {
        // Gan tuoi cong nhan moi.
        this.age = newAge;
    }

    /**
     * Tra ve muc luong ket qua sau dieu chinh.
     */
    public double getSalary() {
        // Tra ve muc luong sau dieu chinh da luu.
        return this.salary;
    }

    /**
     * Cap nhat muc luong ket qua sau dieu chinh.
     */
    public void setSalary(double newSalary) {
        // Gan muc luong sau dieu chinh moi.
        this.salary = newSalary;
    }

    /**
     * Tra ve trang thai tang hoac giam luong.
     */
    public SalaryStatus getStatus() {
        // Tra ve trang thai dieu chinh da luu.
        return this.status;
    }

    /**
     * Cap nhat trang thai tang hoac giam luong.
     */
    public void setStatus(SalaryStatus newStatus) {
        // Gan trang thai dieu chinh moi.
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

    /**
     * So sanh hai ban ghi SalaryHistory tang dan theo workerId, sau do theo adjustDate.
     */
    @Override
    public int compareTo(SalaryHistory otherHistory) {
        int compareResult = 0;

        // Dat ban ghi khac null dung truoc tham chieu null mot cach an toan.
        if (otherHistory == null) {
            return 1;
        }

        // So sanh Id cong nhan tang dan khong phan biet hoa thuong.
        compareResult = this.workerId.compareToIgnoreCase(otherHistory.getWorkerId());

        // Phan dinh thu tu tang dan theo ngay dieu chinh khi trung Id.
        if ((compareResult == 0)
                && (this.adjustDate != null)
                && (otherHistory.getAdjustDate() != null)) {
            compareResult = this.adjustDate.compareTo(otherHistory.getAdjustDate());
        }

        return compareResult;
    }
}
