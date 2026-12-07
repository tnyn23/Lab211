package model;

import constants.SalaryStatus;
import java.time.LocalDate;

public class SalaryHistory {

    private final double salaryAfter;
    private final SalaryStatus status;
    private final LocalDate date;

    // Khoi tao ban ghi lich su thay doi luong
    public SalaryHistory(
            double newSalaryAfter,
            SalaryStatus newStatus,
            LocalDate newDate
    ) {
        this.salaryAfter = newSalaryAfter;
        this.status = newStatus;
        this.date = newDate;
    }

    // Lay muc luong sau dieu chinh
    public double getSalaryAfter() {
        return this.salaryAfter;
    }

    // Lay trang thai tang hoac giam luong
    public SalaryStatus getStatus() {
        return this.status;
    }

    // Lay ngay dieu chinh luong
    public LocalDate getDate() {
        return this.date;
    }
}
