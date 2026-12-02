package service;

import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import exception.CountryBusinessException;
import java.util.List;

public interface ICountryService {

    /**
     * Validates business rules and stores a new East Asia country.
     */
    void addCountry(CountryRequestDTO requestDto) throws CountryBusinessException;

    /**
     * Retrieves all entered countries in their original insertion order.
     */
    List<CountryResponseDTO> getAllCountryList();

    /**
     * Searches countries whose name contains the given keyword (case-insensitive).
     */
    List<CountryResponseDTO> searchCountryListByName(String rawKeyword)
            throws CountryBusinessException;

    /**
     * Returns all countries sorted ascending by name without mutating repository order.
     */
    List<CountryResponseDTO> getSortedCountryListByName();
}
