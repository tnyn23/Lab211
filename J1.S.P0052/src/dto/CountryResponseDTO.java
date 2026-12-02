package dto;

public class CountryResponseDTO {

    private String countryCode;
    private String countryName;
    private double totalArea;
    private String countryTerrain;

    /**
     * Constructs a CountryResponseDTO with display-ready country data.
     */
    public CountryResponseDTO(
            String newCountryCode,
            String newCountryName,
            double newTotalArea,
            String newCountryTerrain) {
        // Store country attributes transferred to the presentation layer.
        this.countryCode = newCountryCode;
        this.countryName = newCountryName;
        this.totalArea = newTotalArea;
        this.countryTerrain = newCountryTerrain;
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
}
