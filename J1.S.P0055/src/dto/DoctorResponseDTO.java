package dto;

public class DoctorResponseDTO {

    private String code = "";
    private String name = "";
    private String specialization = "";
    private int availability = 0;

    /**
     * Constructs a DoctorResponseDTO with display fields for one doctor.
     */
    public DoctorResponseDTO(String newCode, String newName, String newSpecialization,
            int newAvailability) {
        // Initialize response DTO display attributes.
        this.code = newCode;
        this.name = newName;
        this.specialization = newSpecialization;
        this.availability = newAvailability;
    }

    /**
     * Returns the doctor code for display.
     */
    public String getCode() {
        return this.code;
    }

    /**
     * Returns the doctor name for display.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the doctor specialization for display.
     */
    public String getSpecialization() {
        return this.specialization;
    }

    /**
     * Returns the doctor availability count for display.
     */
    public int getAvailability() {
        return this.availability;
    }

    /**
     * Formats the doctor response record as an aligned table row.
     */
    @Override
    public String toString() {
        // Format fields to match Message.TABLE_HEADER column widths.
        return String.format(
                "%-10s %-18s %-20s %-12d",
                this.code,
                this.name,
                this.specialization,
                this.availability
        );
    }
}
