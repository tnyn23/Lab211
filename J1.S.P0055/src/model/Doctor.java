package model;

public class Doctor {

    private String code = "";
    private String name = "";
    private String specialization = "";
    private int availability = 0;

    /**
     * Khoi tao thuc the Doctor voi day du cac truong bat buoc.
     */
    public Doctor(String newCode, String newName, String newSpecialization,
            int newAvailability) {
        // Khoi tao cac thuoc tinh cho thuc the bac si.
        this.code = newCode;
        this.name = newName;
        this.specialization = newSpecialization;
        this.availability = newAvailability;
    }

    /**
     * Tra ve ma dinh danh duy nhat cua bac si.
     */
    public String getCode() {
        return this.code;
    }

    /**
     * Tra ve ten cua bac si.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Cap nhat ten cua bac si.
     */
    public void setName(String newName) {
        // Luu ten bac si moi.
        this.name = newName;
    }

    /**
     * Tra ve chuyen khoa cua bac si.
     */
    public String getSpecialization() {
        return this.specialization;
    }

    /**
     * Cap nhat chuyen khoa cua bac si.
     */
    public void setSpecialization(String newSpecialization) {
        // Luu chuyen khoa moi.
        this.specialization = newSpecialization;
    }

    /**
     * Tra ve so ca truc cua bac si.
     */
    public int getAvailability() {
        return this.availability;
    }

    /**
     * Cap nhat so ca truc cua bac si.
     */
    public void setAvailability(int newAvailability) {
        // Luu so ca truc moi.
        this.availability = newAvailability;
    }

    /**
     * Dinh dang ban ghi bac si thanh mot dong can le theo bang.
     */
    @Override
    public String toString() {
        // Tao dong can le khop voi cac cot cua Message.TABLE_HEADER.
        return String.format(
                "%-10s %-18s %-20s %-12d",
                this.code,
                this.name,
                this.specialization,
                this.availability
        );
    }
}
