package dto;

public class SalaryAdjustRequestDTO {

    private String workerId = "";
    private double adjustAmount = 0.0;

    /**
     * Constructs an empty SalaryAdjustRequestDTO with default values.
     */
    public SalaryAdjustRequestDTO() {
        // Keep field defaults initialized at declaration.
    }

    /**
     * Returns the target worker Id.
     */
    public String getWorkerId() {
        // Return stored worker Id.
        return this.workerId;
    }

    /**
     * Sets the target worker Id.
     */
    public void setWorkerId(String newWorkerId) {
        // Update stored worker Id.
        this.workerId = newWorkerId;
    }

    /**
     * Returns the salary adjustment amount.
     */
    public double getAdjustAmount() {
        // Return stored adjustment amount.
        return this.adjustAmount;
    }

    /**
     * Sets the salary adjustment amount.
     */
    public void setAdjustAmount(double newAdjustAmount) {
        // Update stored adjustment amount.
        this.adjustAmount = newAdjustAmount;
    }
}
