package dto;

public class DoctorRequestDTO {

    private String code = "";
    private String name = "";
    private String specialization = "";
    private Integer availability = null;
    private String searchText = "";

    /**
     * Khoi tao mot doi tuong DoctorRequestDTO rong.
     */
    public DoctorRequestDTO() {
    }

    /**
     * Tra ve ma bac si trong request DTO.
     */
    public String getCode() {
        return this.code;
    }

    /**
     * Gan ma bac si cho request DTO.
     */
    public void setCode(String newCode) {
        // Luu ma bac si nguoi dung nhap.
        this.code = newCode;
    }

    /**
     * Tra ve ten bac si trong request DTO.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gan ten bac si cho request DTO.
     */
    public void setName(String newName) {
        // Luu ten bac si nguoi dung nhap.
        this.name = newName;
    }

    /**
     * Tra ve chuyen khoa trong request DTO.
     */
    public String getSpecialization() {
        return this.specialization;
    }

    /**
     * Gan chuyen khoa cho request DTO.
     */
    public void setSpecialization(String newSpecialization) {
        // Luu chuyen khoa nguoi dung nhap.
        this.specialization = newSpecialization;
    }

    /**
     * Tra ve so ca truc, hoac null neu giu nguyen khi cap nhat.
     */
    public Integer getAvailability() {
        return this.availability;
    }

    /**
     * Gan so ca truc cho request DTO.
     */
    public void setAvailability(Integer newAvailability) {
        // Luu so ca truc (cho phep null khi cap nhat khong doi).
        this.availability = newAvailability;
    }

    /**
     * Tra ve tu khoa dung de tim kiem bac si.
     */
    public String getSearchText() {
        return this.searchText;
    }

    /**
     * Gan tu khoa tim kiem bac si cho request DTO.
     */
    public void setSearchText(String newSearchText) {
        // Luu tu khoa tim kiem nguoi dung nhap.
        this.searchText = newSearchText;
    }
}
