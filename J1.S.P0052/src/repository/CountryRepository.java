package repository;

import java.util.ArrayList;
import java.util.List;
import model.EastAsiaCountries;

public class CountryRepository implements ICountryRepository {

    private final List<EastAsiaCountries> countryList;

    /**
     * Constructs a CountryRepository with an empty in-memory list.
     */
    public CountryRepository() {
        // Initialize in-memory country collection.
        this.countryList = new ArrayList<>();
    }

    /**
     * Appends a new country to the repository list.
     */
    @Override
    public void saveCountry(EastAsiaCountries newCountry) {
        // Save entry only when country instance is non-null.
        if (newCountry != null) {
            this.countryList.add(newCountry);
        }
    }

    /**
     * Returns a defensive copy of all stored countries.
     */
    @Override
    public List<EastAsiaCountries> findAllCountryList() {
        List<EastAsiaCountries> copiedCountryList = new ArrayList<>(this.countryList);

        // Return defensive copy so callers cannot mutate repository order.
        return copiedCountryList;
    }

    /**
     * Returns true if any stored country matches the given code ignoring case.
     */
    @Override
    public boolean existsByCodeIgnoreCase(String targetCode) {
        // Reject null search codes immediately.
        if (targetCode == null) {
            return false;
        }

        // Scan existing countries for a case-insensitive code match.
        for (EastAsiaCountries currentCountry : this.countryList) {
            if (currentCountry.getCountryCode().equalsIgnoreCase(targetCode)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Returns the current number of stored countries.
     */
    @Override
    public int countCountries() {
        int totalCount = 0;

        // Read current collection size.
        totalCount = this.countryList.size();
        return totalCount;
    }
}
