package model;

import constants.Constants;
import java.util.Locale;

public class EastAsiaCountries extends Country implements Comparable<EastAsiaCountries> {

    private String countryTerrain;

    /**
     * Constructs an EastAsiaCountries instance with default empty attributes.
     */
    public EastAsiaCountries() {
        // Delegate base field initialization to Country superclass.
        super();
        this.countryTerrain = "";
    }

    /**
     * Constructs an EastAsiaCountries instance with code, name, area, and terrain.
     */
    public EastAsiaCountries(
            String newCountryCode,
            String newCountryName,
            double newTotalArea,
            String newCountryTerrain) {
        // Initialize inherited country attributes and East Asia terrain field.
        super(newCountryCode, newCountryName, newTotalArea);
        this.countryTerrain = newCountryTerrain;
    }

    /**
     * Returns the terrain description of the country.
     */
    public String getCountryTerrain() {
        // Return stored country terrain.
        return this.countryTerrain;
    }

    /**
     * Updates the terrain description of the country.
     */
    public void setCountryTerrain(String newCountryTerrain) {
        // Assign updated country terrain.
        this.countryTerrain = newCountryTerrain;
    }

    /**
     * Compares two countries ascending by name (case-insensitive), then by code.
     */
    @Override
    public int compareTo(EastAsiaCountries otherCountry) {
        int nameComparison = 0;

        // Compare country names case-insensitively first.
        nameComparison = this.getCountryName()
                .compareToIgnoreCase(otherCountry.getCountryName());

        if (nameComparison != 0) {
            return nameComparison;
        }

        // Break ties deterministically by country code.
        return this.getCountryCode().compareToIgnoreCase(otherCountry.getCountryCode());
    }

    /**
     * Formats all East Asia country columns including terrain.
     */
    @Override
    public String toString() {
        String formattedLine = "";

        // Format code, name, total area, and terrain using shared table pattern.
        formattedLine = String.format(
                Locale.US,
                Constants.TABLE_ROW_FORMAT,
                this.getCountryCode(),
                this.getCountryName(),
                this.getTotalArea(),
                this.countryTerrain);
        return formattedLine;
    }
}
