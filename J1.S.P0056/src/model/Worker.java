package model;

public class Worker {

    private String workerId = "";
    private String workerName = "";
    private int age = 0;
    private double salary = 0.0;
    private String workLocation = "";

    /**
     * Constructs an empty Worker entity with default values.
     */
    public Worker() {
        // Keep field defaults initialized at declaration.
    }

    /**
     * Constructs a Worker entity with all required fields.
     */
    public Worker(
            String newWorkerId,
            String newWorkerName,
            int newAge,
            double newSalary,
            String newWorkLocation
    ) {
        // Assign all fields from constructor arguments.
        this.workerId = newWorkerId;
        this.workerName = newWorkerName;
        this.age = newAge;
        this.salary = newSalary;
        this.workLocation = newWorkLocation;
    }

    /**
     * Returns the worker Id code.
     */
    public String getWorkerId() {
        // Return stored worker Id.
        return this.workerId;
    }

    /**
     * Sets the worker Id code.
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
     * Returns the worker current salary.
     */
    public double getSalary() {
        // Return stored worker salary.
        return this.salary;
    }

    /**
     * Sets the worker current salary.
     */
    public void setSalary(double newSalary) {
        // Update stored worker salary.
        this.salary = newSalary;
    }

    /**
     * Returns the worker work location.
     */
    public String getWorkLocation() {
        // Return stored work location.
        return this.workLocation;
    }

    /**
     * Sets the worker work location.
     */
    public void setWorkLocation(String newWorkLocation) {
        // Update stored work location.
        this.workLocation = newWorkLocation;
    }
}
