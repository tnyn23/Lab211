package dto;

public class DoctorResponseDTO {

    private String code = "";
    private String name = "";
    private String specialization = "";
    private int availability = 0;

    /**
     * Khoi tao DoctorResponseDTO voi cac truong hien thi cua mot bac si.
     */
    public DoctorResponseDTO(String newCode, String newName, String newSpecialization,
            int newAvailability) {
        // Khoi tao cac thuoc tinh hien thi cho response DTO.
        this.code = newCode;
        this.name = newName;
        this.specialization = newSpecialization;
        this.availability = newAvailability;
    }

    /**
     * Tra ve ma bac si de hien thi.
     */
    public String getCode() {
        return this.code;
    }

    /**
     * Tra ve ten bac si de hien thi.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Tra ve chuyen khoa bac si de hien thi.
     */
    public String getSpecialization() {
        return this.specialization;
    }

    /**
     * Tra ve so ca truc cua bac si de hien thi.
     */
    public int getAvailability() {
        return this.availability;
    }

    /**
     * Dinh dang ban ghi bac si thanh mot dong can le theo bang.
     */
    @Override
    public String toString() {
        // Dinh dang cac truong khop voi do rong cot cua Message.TABLE_HEADER.
        return String.format(
                "%-10s %-18s %-20s %-12d",
                this.code,
                this.name,
                this.specialization,
                this.availability
        );
    }
}
