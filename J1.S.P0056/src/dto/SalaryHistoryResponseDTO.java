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
     * Constructs a SalaryHistoryResponseDTO with all display attributes.
     */
    public SalaryHistoryResponseDTO(
            String newWorkerId,
            String newWorkerName,
            int newAge,
            double newSalary,
            SalaryStatus newStatus,
            LocalDate newAdjustDate
    ) {
        // Assign response fields from constructor arguments.
        this.workerId = newWorkerId;
        this.workerName = newWorkerName;
        this.age = newAge;
        this.salary = newSalary;
        this.status = newStatus;
        this.adjustDate = newAdjustDate;
    }

    /**
     * Returns the worker Id.
     */
    public String getWorkerId() {
        // Return stored worker Id.
        return this.workerId;
    }

    /**
     * Sets the worker Id.
     */
    public void setWorkerId(String newWorkerId) {
        // Update stored worker Id.
        this.workerId = newWorkerId;
    }

    /**
     * Returns the worker name.
     */
    public String getWorkerName() {
        // Return stored worker name.
        return this.workerName;
    }

    /**
     * Sets the worker name.
     */
    public void setWorkerName(String newWorkerName) {
        // Update stored worker name.
        this.workerName = newWorkerName;
    }

    /**
     * Returns the worker age.
     */
    public int getAge() {
        // Return stored worker age.
        return this.age;
    }

    /**
     * Sets the worker age.
     */
    public void setAge(int newAge) {
        // Update stored worker age.
        this.age = newAge;
    }

    /**
     * Returns the salary after adjustment.
     */
    public double getSalary() {
        // Return stored salary.
        return this.salary;
    }

    /**
     * Sets the salary after adjustment.
     */
    public void setSalary(double newSalary) {
        // Update stored salary.
        this.salary = newSalary;
    }

    /**
     * Returns the salary status direction.
     */
    public SalaryStatus getStatus() {
        // Return stored status.
        return this.status;
    }

    /**
     * Sets the salary status direction.
     */
    public void setStatus(SalaryStatus newStatus) {
        // Update stored status.
        this.status = newStatus;
    }

    /**
     * Returns the salary adjustment date.
     */
    public LocalDate getAdjustDate() {
        // Return stored adjustment date.
        return this.adjustDate;
    }

    /**
     * Sets the salary adjustment date.
     */
    public void setAdjustDate(LocalDate newAdjustDate) {
        // Update stored adjustment date.
        this.adjustDate = newAdjustDate;
    }
}
