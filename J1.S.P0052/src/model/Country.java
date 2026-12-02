package model;

import constants.Constants;
import java.util.Locale;

public class Country {

    private String countryCode;
    private String countryName;
    private double totalArea;

    /**
     * Constructs a Country with default empty attributes.
     */
    public Country() {
        // Initialize default country state values.
        this.countryCode = "";
        this.countryName = "";
        this.totalArea = 0.0;
    }

    /**
     * Constructs a Country with the specified code, name, and total area.
     */
    public Country(String newCountryCode, String newCountryName, double newTotalArea) {
        // Initialize core country fields from constructor arguments.
        this.countryCode = newCountryCode;
        this.countryName = newCountryName;
        this.totalArea = newTotalArea;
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
     * Returns the total area of the country.
     */
    public double getTotalArea() {
        // Return stored total area value.
        return this.totalArea;
    }

    /**
     * Updates the total area of the country.
     */
    public void setTotalArea(double newTotalArea) {
        // Assign updated total area value.
        this.totalArea = newTotalArea;
    }

    /**
     * Formats the base country attributes into aligned columns.
     */
    @Override
    public String toString() {
        String formattedLine = "";

        // Format code, name, and total area with US decimal notation.
        formattedLine = String.format(
                Locale.US,
                Constants.BASE_ROW_FORMAT,
                this.countryCode,
                this.countryName,
                this.totalArea);
        return formattedLine;
    }
}
