package dto;

public class CountryResponseDTO {

    private String countryCode;
    private String countryName;
    private double totalArea;
    private String countryTerrain;

    /**
     * Khoi tao CountryResponseDTO voi du lieu quoc gia san sang hien thi.
     */
    public CountryResponseDTO(
            String newCountryCode,
            String newCountryName,
            double newTotalArea,
            String newCountryTerrain) {
        // Luu cac thuoc tinh quoc gia de truyen sang tang hien thi.
        this.countryCode = newCountryCode;
        this.countryName = newCountryName;
        this.totalArea = newTotalArea;
        this.countryTerrain = newCountryTerrain;
    }

    /**
     * Tra ve ma quoc gia.
     */
    public String getCountryCode() {
        // Tra ve ma quoc gia da luu.
        return this.countryCode;
    }

    /**
     * Cap nhat ma quoc gia.
     */
    public void setCountryCode(String newCountryCode) {
        // Gan ma quoc gia moi.
        this.countryCode = newCountryCode;
    }

    /**
     * Tra ve ten quoc gia.
     */
    public String getCountryName() {
        // Tra ve ten quoc gia da luu.
        return this.countryName;
    }

    /**
     * Cap nhat ten quoc gia.
     */
    public void setCountryName(String newCountryName) {
        // Gan ten quoc gia moi.
        this.countryName = newCountryName;
    }

    /**
     * Tra ve tong dien tich.
     */
    public double getTotalArea() {
        // Tra ve tong dien tich da luu.
        return this.totalArea;
    }

    /**
     * Cap nhat tong dien tich.
     */
    public void setTotalArea(double newTotalArea) {
        // Gan tong dien tich moi.
        this.totalArea = newTotalArea;
    }

    /**
     * Tra ve dia hinh quoc gia.
     */
    public String getCountryTerrain() {
        // Tra ve dia hinh quoc gia da luu.
        return this.countryTerrain;
    }

    /**
     * Cap nhat dia hinh quoc gia.
     */
    public void setCountryTerrain(String newCountryTerrain) {
        // Gan dia hinh quoc gia moi.
        this.countryTerrain = newCountryTerrain;
    }
}
