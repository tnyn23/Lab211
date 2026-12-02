package service;

import constants.Constants;
import constants.Message;
import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import exception.CountryBusinessException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import model.EastAsiaCountries;
import repository.ICountryRepository;

public class CountryService implements ICountryService {

    private final ICountryRepository countryRepository;

    /**
     * Constructs a CountryService with the required repository dependency.
     */
    public CountryService(ICountryRepository newCountryRepository) {
        // Store injected repository reference.
        this.countryRepository = newCountryRepository;
    }

    /**
     * Validates capacity, uniqueness, and field rules before saving a new country.
     */
    @Override
    public void addCountry(CountryRequestDTO requestDto) throws CountryBusinessException {
        String trimmedCode = "";
        String trimmedName = "";
        String trimmedTerrain = "";
        double areaValue = 0.0;
        StringBuilder errorBuilder = new StringBuilder();
        EastAsiaCountries newCountry = null;

        // Guard against null request payload.
        if (requestDto == null) {
            throw new CountryBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Enforce maximum limit of 11 East Asia countries.
        if (this.countryRepository.countCountries() >= Constants.MAX_COUNTRIES) {
            throw new CountryBusinessException(Message.ERROR_MAX_COUNTRIES);
        }

        // Validate non-empty text fields and strictly positive area.
        trimmedCode = this.requireNonEmptyField(requestDto.getCountryCode());
        trimmedName = this.requireNonEmptyField(requestDto.getCountryName());
        trimmedTerrain = this.requireNonEmptyField(requestDto.getCountryTerrain());
        areaValue = requestDto.getTotalArea();

        if ((areaValue <= Constants.MIN_TOTAL_AREA)
                || Double.isNaN(areaValue)
                || Double.isInfinite(areaValue)) {
            throw new CountryBusinessException(Message.ERROR_POSITIVE_AREA);
        }

        // Prevent duplicate country codes regardless of letter case.
        if (this.countryRepository.existsByCodeIgnoreCase(trimmedCode)) {
            errorBuilder.append(Message.ERROR_DUPLICATE_CODE);
            errorBuilder.append(trimmedCode);
            throw new CountryBusinessException(errorBuilder.toString());
        }

        // Construct domain entity and persist via repository.
        newCountry = new EastAsiaCountries(
                trimmedCode,
                trimmedName,
                areaValue,
                trimmedTerrain);
        this.countryRepository.saveCountry(newCountry);
    }

    /**
     * Retrieves all stored countries in insertion order as response DTOs.
     */
    @Override
    public List<CountryResponseDTO> getAllCountryList() {
        List<EastAsiaCountries> storedCountryList = this.countryRepository.findAllCountryList();
        List<CountryResponseDTO> responseList = this.convertToResponseList(storedCountryList);

        // Return mapped DTO list preserving repository insertion order.
        return responseList;
    }

    /**
     * Searches stored countries by case-insensitive partial name match.
     */
    @Override
    public List<CountryResponseDTO> searchCountryListByName(String rawKeyword)
            throws CountryBusinessException {
        String normalizedKeyword = "";
        List<EastAsiaCountries> storedCountryList = null;
        List<EastAsiaCountries> matchedCountryList = new ArrayList<>();
        List<CountryResponseDTO> responseList = null;

        // Validate search keyword is not null or blank.
        normalizedKeyword = this.requireNonEmptyField(rawKeyword).toLowerCase(Locale.ROOT);
        storedCountryList = this.countryRepository.findAllCountryList();

        // Filter countries whose name contains the normalized keyword.
        for (EastAsiaCountries currentCountry : storedCountryList) {
            String normalizedName = currentCountry.getCountryName().toLowerCase(Locale.ROOT);

            if (normalizedName.contains(normalizedKeyword)) {
                matchedCountryList.add(currentCountry);
            }
        }

        responseList = this.convertToResponseList(matchedCountryList);
        return responseList;
    }

    /**
     * Returns all stored countries sorted ascending by name without mutating repository order.
     */
    @Override
    public List<CountryResponseDTO> getSortedCountryListByName() {
        List<EastAsiaCountries> sortedCountryList = this.countryRepository.findAllCountryList();
        List<CountryResponseDTO> responseList = null;

        // Sort defensive copy using EastAsiaCountries Comparable implementation.
        Collections.sort(sortedCountryList);
        responseList = this.convertToResponseList(sortedCountryList);
        return responseList;
    }

    /**
     * Ensures a required string field is non-null and non-blank, returning its trimmed value.
     */
    private String requireNonEmptyField(String rawField) throws CountryBusinessException {
        String trimmedField = "";

        // Reject missing or whitespace-only text values.
        if ((rawField == null) || rawField.trim().isEmpty()) {
            throw new CountryBusinessException(Message.ERROR_EMPTY);
        }

        trimmedField = rawField.trim();
        return trimmedField;
    }

    /**
     * Converts a list of EastAsiaCountries entities into CountryResponseDTO objects.
     */
    private List<CountryResponseDTO> convertToResponseList(
            List<EastAsiaCountries> sourceCountryList) {
        List<CountryResponseDTO> responseList = new ArrayList<>();

        // Map each domain model instance into a decoupled response DTO.
        for (EastAsiaCountries currentCountry : sourceCountryList) {
            CountryResponseDTO responseDto = new CountryResponseDTO(
                    currentCountry.getCountryCode(),
                    currentCountry.getCountryName(),
                    currentCountry.getTotalArea(),
                    currentCountry.getCountryTerrain());
            responseList.add(responseDto);
        }

        return responseList;
    }
}
