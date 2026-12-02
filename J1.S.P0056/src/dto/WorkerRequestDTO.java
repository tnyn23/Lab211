package dto;

public class WorkerRequestDTO {

    private String workerId = "";
    private String workerName = "";
    private int age = 0;
    private double salary = 0.0;
    private String workLocation = "";

    /**
     * Constructs an empty WorkerRequestDTO with default values.
     */
    public WorkerRequestDTO() {
        // Keep field defaults initialized at declaration.
    }

    /**
     * Returns the requested worker Id.
     */
    public String getWorkerId() {
        // Return stored worker Id.
        return this.workerId;
    }

    /**
     * Sets the requested worker Id.
     */
    public void setWorkerId(String newWorkerId) {
        // Update stored worker Id.
        this.workerId = newWorkerId;
    }

    /**
     * Returns the requested worker name.
     */
    public String getWorkerName() {
        // Return stored worker name.
        return this.workerName;
    }

    /**
     * Sets the requested worker name.
     */
    public void setWorkerName(String newWorkerName) {
        // Update stored worker name.
        this.workerName = newWorkerName;
    }

    /**
     * Returns the requested worker age.
     */
    public int getAge() {
        // Return stored worker age.
        return this.age;
    }

    /**
     * Sets the requested worker age.
     */
    public void setAge(int newAge) {
        // Update stored worker age.
        this.age = newAge;
    }

    /**
     * Returns the requested worker initial salary.
     */
    public double getSalary() {
        // Return stored worker salary.
        return this.salary;
    }

    /**
     * Sets the requested worker initial salary.
     */
    public void setSalary(double newSalary) {
        // Update stored worker salary.
        this.salary = newSalary;
    }

    /**
     * Returns the requested work location.
     */
    public String getWorkLocation() {
        // Return stored work location.
        return this.workLocation;
    }

    /**
     * Sets the requested work location.
     */
    public void setWorkLocation(String newWorkLocation) {
        // Update stored work location.
        this.workLocation = newWorkLocation;
    }
}
