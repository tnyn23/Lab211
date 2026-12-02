package dto;

public class CountryRequestDTO {

    private String countryCode;
    private String countryName;
    private double totalArea;
    private String countryTerrain;
    private String searchKeyword;

    /**
     * Khoi tao CountryRequestDTO rong voi gia tri mac dinh.
     */
    public CountryRequestDTO() {
        // Gan gia tri mac dinh an toan cho cac truong chuoi va so.
        this.countryCode = "";
        this.countryName = "";
        this.totalArea = 0.0;
        this.countryTerrain = "";
        this.searchKeyword = "";
    }

    /**
     * Khoi tao CountryRequestDTO cho nghiep vu them quoc gia moi.
     */
    public CountryRequestDTO(
            String newCountryCode,
            String newCountryName,
            double newTotalArea,
            String newCountryTerrain) {
        // Luu cac truong dau vao da kiem tra cho thao tac tao quoc gia.
        this.countryCode = newCountryCode;
        this.countryName = newCountryName;
        this.totalArea = newTotalArea;
        this.countryTerrain = newCountryTerrain;
        this.searchKeyword = "";
    }

    /**
     * Khoi tao CountryRequestDTO cho nghiep vu tim kiem quoc gia theo ten.
     */
    public CountryRequestDTO(String newSearchKeyword) {
        // Luu tu khoa tim kiem va giu cac truong tao moi o gia tri mac dinh.
        this.countryCode = "";
        this.countryName = "";
        this.totalArea = 0.0;
        this.countryTerrain = "";
        this.searchKeyword = newSearchKeyword;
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

    /**
     * Tra ve tu khoa tim kiem.
     */
    public String getSearchKeyword() {
        // Tra ve tu khoa tim kiem da luu.
        return this.searchKeyword;
    }

    /**
     * Cap nhat tu khoa tim kiem.
     */
    public void setSearchKeyword(String newSearchKeyword) {
        // Gan tu khoa tim kiem moi.
        this.searchKeyword = newSearchKeyword;
    }
}
