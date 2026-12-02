package view;

import constants.Constants;
import constants.Message;
import dto.CountryResponseDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CountryView {

    private List<CountryResponseDTO> countryResponseList;
    private String statusMessage;

    /**
     * Constructs a CountryView with empty display state.
     */
    public CountryView() {
        // Initialize view fields to safe non-null defaults.
        this.countryResponseList = new ArrayList<>();
        this.statusMessage = "";
    }

    /**
     * Sets the list of country response DTOs to be rendered.
     */
    public void setCountryResponseList(List<CountryResponseDTO> newCountryResponseList) {
        // Copy incoming list or reset to an empty list when null.
        if (newCountryResponseList == null) {
            this.countryResponseList = new ArrayList<>();
        } else {
            this.countryResponseList = new ArrayList<>(newCountryResponseList);
        }
    }

    /**
     * Sets the status or feedback message to be rendered.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Normalize null status message to empty string.
        if (newStatusMessage == null) {
            this.statusMessage = "";
        } else {
            this.statusMessage = newStatusMessage;
        }
    }

    /**
     * Formats either the country table or status notice and prints once to console.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();
        String headerLine = "";

        // Build formatted table when country records exist, otherwise show status message.
        if (this.countryResponseList.isEmpty()) {
            outputBuilder.append(this.statusMessage);
        } else {
            headerLine = String.format(
                    Locale.US,
                    Constants.TABLE_HEADER_FORMAT,
                    Message.HEADER_CODE,
                    Message.HEADER_NAME,
                    Message.HEADER_TOTAL_AREA,
                    Message.HEADER_TERRAIN);
            outputBuilder.append(headerLine);

            // Append one aligned table row per country DTO.
            for (CountryResponseDTO currentCountry : this.countryResponseList) {
                String rowLine = String.format(
                        Locale.US,
                        Constants.TABLE_ROW_FORMAT,
                        currentCountry.getCountryCode(),
                        currentCountry.getCountryName(),
                        currentCountry.getTotalArea(),
                        currentCountry.getCountryTerrain());
                outputBuilder.append("\n");
                outputBuilder.append(rowLine);
            }

            // Append optional status text below the table when provided.
            if (!this.statusMessage.isEmpty()) {
                outputBuilder.append("\n");
                outputBuilder.append(this.statusMessage);
            }
        }

        // Emit complete output in a single console print statement.
        System.out.println(outputBuilder.toString());
    }
}
