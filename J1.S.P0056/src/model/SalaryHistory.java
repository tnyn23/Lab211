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
     * Constructs a SalaryHistory record with all required attributes.
     */
    public SalaryHistory(
            String newWorkerId,
            String newWorkerName,
            int newAge,
            double newSalary,
            SalaryStatus newStatus,
            LocalDate newAdjustDate
    ) {
        // Assign all snapshot fields from constructor arguments.
        this.workerId = newWorkerId;
        this.workerName = newWorkerName;
        this.age = newAge;
        this.salary = newSalary;
        this.status = newStatus;
        this.adjustDate = newAdjustDate;
    }

    /**
     * Returns the worker Id for this history record.
     */
    public String getWorkerId() {
        // Return stored worker Id.
        return this.workerId;
    }

    /**
     * Sets the worker Id for this history record.
     */
    public void setWorkerId(String newWorkerId) {
        // Update stored worker Id.
        this.workerId = newWorkerId;
    }

    /**
     * Returns the worker name for this history record.
     */
    public String getWorkerName() {
        // Return stored worker name.
        return this.workerName;
    }

    /**
     * Sets the worker name for this history record.
     */
    public void setWorkerName(String newWorkerName) {
        // Update stored worker name.
        this.workerName = newWorkerName;
    }

    /**
     * Returns the worker age at the time of adjustment.
     */
    public int getAge() {
        // Return stored worker age.
        return this.age;
    }

    /**
     * Sets the worker age at the time of adjustment.
     */
    public void setAge(int newAge) {
        // Update stored worker age.
        this.age = newAge;
    }

    /**
     * Returns the resulting salary after adjustment.
     */
    public double getSalary() {
        // Return stored adjusted salary.
        return this.salary;
    }

    /**
     * Sets the resulting salary after adjustment.
     */
    public void setSalary(double newSalary) {
        // Update stored adjusted salary.
        this.salary = newSalary;
    }

    /**
     * Returns the salary adjustment direction status.
     */
    public SalaryStatus getStatus() {
        // Return stored adjustment status.
        return this.status;
    }

    /**
     * Sets the salary adjustment direction status.
     */
    public void setStatus(SalaryStatus newStatus) {
        // Update stored adjustment status.
        this.status = newStatus;
    }

    /**
     * Returns the date of the salary adjustment.
     */
    public LocalDate getAdjustDate() {
        // Return stored adjustment date.
        return this.adjustDate;
    }

    /**
     * Sets the date of the salary adjustment.
     */
    public void setAdjustDate(LocalDate newAdjustDate) {
        // Update stored adjustment date.
        this.adjustDate = newAdjustDate;
    }

    /**
     * Compares two SalaryHistory records ascending by workerId, then adjustDate.
     */
    @Override
    public int compareTo(SalaryHistory otherHistory) {
        int compareResult = 0;

        // Place non-null records before null references safely.
        if (otherHistory == null) {
            return 1;
        }

        // Compare worker Ids ascending without case sensitivity.
        compareResult = this.workerId.compareToIgnoreCase(otherHistory.getWorkerId());

        // Tie-break by adjustment date ascending when Ids match.
        if ((compareResult == 0)
                && (this.adjustDate != null)
                && (otherHistory.getAdjustDate() != null)) {
            compareResult = this.adjustDate.compareTo(otherHistory.getAdjustDate());
        }

        return compareResult;
    }
}
