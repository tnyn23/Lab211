package dto;

public class CountryRequestDTO {

    private String countryCode;
    private String countryName;
    private double totalArea;
    private String countryTerrain;
    private String searchKeyword;

    /**
     * Constructs an empty CountryRequestDTO with default values.
     */
    public CountryRequestDTO() {
        // Initialize all string and numeric request fields to safe defaults.
        this.countryCode = "";
        this.countryName = "";
        this.totalArea = 0.0;
        this.countryTerrain = "";
        this.searchKeyword = "";
    }

    /**
     * Constructs a CountryRequestDTO for adding a new country.
     */
    public CountryRequestDTO(
            String newCountryCode,
            String newCountryName,
            double newTotalArea,
            String newCountryTerrain) {
        // Store validated input fields for country creation.
        this.countryCode = newCountryCode;
        this.countryName = newCountryName;
        this.totalArea = newTotalArea;
        this.countryTerrain = newCountryTerrain;
        this.searchKeyword = "";
    }

    /**
     * Constructs a CountryRequestDTO for searching countries by name keyword.
     */
    public CountryRequestDTO(String newSearchKeyword) {
        // Store search keyword while leaving creation fields at defaults.
        this.countryCode = "";
        this.countryName = "";
        this.totalArea = 0.0;
        this.countryTerrain = "";
        this.searchKeyword = newSearchKeyword;
    }

    /**
     * Returns the country code.
     */
    public String getCountryCode() {
        // Return stored country code.
        return this.countryCode;
    }

    /**
     * Updates the country code.
     */
    public void setCountryCode(String newCountryCode) {
        // Assign updated country code.
        this.countryCode = newCountryCode;
    }

    /**
     * Returns the country name.
     */
    public String getCountryName() {
        // Return stored country name.
        return this.countryName;
    }

    /**
     * Updates the country name.
     */
    public void setCountryName(String newCountryName) {
        // Assign updated country name.
        this.countryName = newCountryName;
    }

    /**
     * Returns the total area.
     */
    public double getTotalArea() {
        // Return stored total area.
        return this.totalArea;
    }

    /**
     * Updates the total area.
     */
    public void setTotalArea(double newTotalArea) {
        // Assign updated total area.
        this.totalArea = newTotalArea;
    }

    /**
     * Returns the country terrain.
     */
    public String getCountryTerrain() {
        // Return stored country terrain.
        return this.countryTerrain;
    }

    /**
     * Updates the country terrain.
     */
    public void setCountryTerrain(String newCountryTerrain) {
        // Assign updated country terrain.
        this.countryTerrain = newCountryTerrain;
    }

    /**
     * Returns the search keyword.
     */
    public String getSearchKeyword() {
        // Return stored search keyword.
        return this.searchKeyword;
    }

    /**
     * Updates the search keyword.
     */
    public void setSearchKeyword(String newSearchKeyword) {
        // Assign updated search keyword.
        this.searchKeyword = newSearchKeyword;
    }
}
