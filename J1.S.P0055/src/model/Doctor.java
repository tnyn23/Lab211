package model;

public class Doctor {

    private String code = "";
    private String name = "";
    private String specialization = "";
    private int availability = 0;

    /**
     * Constructs a Doctor entity with all required fields.
     */
    public Doctor(String newCode, String newName, String newSpecialization,
            int newAvailability) {
        // Initialize doctor entity attributes.
        this.code = newCode;
        this.name = newName;
        this.specialization = newSpecialization;
        this.availability = newAvailability;
    }

    /**
     * Returns the unique doctor code.
     */
    public String getCode() {
        return this.code;
    }

    /**
     * Returns the doctor name.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Updates the doctor name.
     */
    public void setName(String newName) {
        // Store updated doctor name.
        this.name = newName;
    }

    /**
     * Returns the doctor specialization.
     */
    public String getSpecialization() {
        return this.specialization;
    }

    /**
     * Updates the doctor specialization.
     */
    public void setSpecialization(String newSpecialization) {
        // Store updated specialization.
        this.specialization = newSpecialization;
    }

    /**
     * Returns the doctor availability count.
     */
    public int getAvailability() {
        return this.availability;
    }

    /**
     * Updates the doctor availability count.
     */
    public void setAvailability(int newAvailability) {
        // Store updated availability count.
        this.availability = newAvailability;
    }

    /**
     * Formats the doctor record as an aligned table row.
     */
    @Override
    public String toString() {
        // Build aligned row matching Message.TABLE_HEADER columns.
        return String.format(
                "%-10s %-18s %-20s %-12d",
                this.code,
                this.name,
                this.specialization,
                this.availability
        );
    }
}
