package dto;

public class DoctorRequestDTO {

    private String code = "";
    private String name = "";
    private String specialization = "";
    private Integer availability = null;
    private String searchText = "";

    /**
     * Constructs an empty DoctorRequestDTO instance.
     */
    public DoctorRequestDTO() {
    }

    /**
     * Returns the doctor code carried by this request DTO.
     */
    public String getCode() {
        return this.code;
    }

    /**
     * Sets the doctor code in this request DTO.
     */
    public void setCode(String newCode) {
        // Store doctor code input.
        this.code = newCode;
    }

    /**
     * Returns the doctor name carried by this request DTO.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Sets the doctor name in this request DTO.
     */
    public void setName(String newName) {
        // Store doctor name input.
        this.name = newName;
    }

    /**
     * Returns the specialization carried by this request DTO.
     */
    public String getSpecialization() {
        return this.specialization;
    }

    /**
     * Sets the specialization in this request DTO.
     */
    public void setSpecialization(String newSpecialization) {
        // Store specialization input.
        this.specialization = newSpecialization;
    }

    /**
     * Returns the availability value, or null when unchanged during update.
     */
    public Integer getAvailability() {
        return this.availability;
    }

    /**
     * Sets the availability value in this request DTO.
     */
    public void setAvailability(Integer newAvailability) {
        // Store availability input (null allowed for optional update).
        this.availability = newAvailability;
    }

    /**
     * Returns the keyword used for searching doctors.
     */
    public String getSearchText() {
        return this.searchText;
    }

    /**
     * Sets the keyword used for searching doctors.
     */
    public void setSearchText(String newSearchText) {
        // Store search keyword input.
        this.searchText = newSearchText;
    }
}
