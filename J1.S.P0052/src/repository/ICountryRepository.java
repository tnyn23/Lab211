package repository;

import java.util.List;
import model.EastAsiaCountries;

public interface ICountryRepository {

    /**
     * Stores an East Asia country entry in the repository.
     */
    void saveCountry(EastAsiaCountries newCountry);

    /**
     * Returns all stored East Asia countries in insertion order.
     */
    List<EastAsiaCountries> findAllCountryList();

    /**
     * Checks whether a country with the given code already exists (case-insensitive).
     */
    boolean existsByCodeIgnoreCase(String targetCode);

    /**
     * Returns the total number of stored countries.
     */
    int countCountries();
}
