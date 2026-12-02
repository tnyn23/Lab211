package controller;

import constants.Message;
import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import exception.CountryBusinessException;
import java.util.ArrayList;
import java.util.List;
import repository.CountryRepository;
import service.CountryService;
import service.ICountryService;
import view.CountryView;

public class CountryController {

    private final ICountryService countryService;
    private final CountryView countryView;

    /**
     * Constructs a CountryController with default service, repository, and view instances.
     */
    public CountryController() {
        // Wire default service and view dependencies for standalone execution.
        this.countryService = new CountryService(new CountryRepository());
        this.countryView = new CountryView();
    }

    /**
     * Constructs a CountryController with injected service and view dependencies.
     */
    public CountryController(ICountryService newCountryService, CountryView newCountryView) {
        // Store externally provided service and view instances.
        this.countryService = newCountryService;
        this.countryView = newCountryView;
    }

    /**
     * Processes adding a new country and renders the status message once.
     */
    public void handleAddCountry(CountryRequestDTO inputDto) {
        String outcomeMessage = "";

        // Delegate country creation to service and capture validation outcome.
        try {
            this.countryService.addCountry(inputDto);
            outcomeMessage = Message.SUCCESS_ADD_COUNTRY;
        } catch (CountryBusinessException ex) {
            outcomeMessage = ex.getMessage();
        }

        // Update view via setters and render exactly once.
        this.countryView.setCountryResponseList(new ArrayList<>());
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }

    /**
     * Retrieves all entered countries in insertion order and renders once.
     */
    public void handleDisplayAllCountries() {
        List<CountryResponseDTO> countryList = this.countryService.getAllCountryList();
        String outcomeMessage = "";

        // Prepare empty-list notice when no countries have been entered yet.
        if (countryList.isEmpty()) {
            outcomeMessage = Message.INFO_EMPTY_LIST;
        }

        // Update view via setters and render exactly once.
        this.countryView.setCountryResponseList(countryList);
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }

    /**
     * Searches countries by name keyword and renders matched rows or notice once.
     */
    public void handleSearchCountryByName(CountryRequestDTO inputDto) {
        List<CountryResponseDTO> matchedCountryList = new ArrayList<>();
        String outcomeMessage = "";
        String keyword = "";

        // Extract search keyword safely when request DTO is provided.
        if (inputDto != null) {
            keyword = inputDto.getSearchKeyword();
        }

        // Execute search and map empty result or business error to status message.
        try {
            matchedCountryList = this.countryService.searchCountryListByName(keyword);

            if (matchedCountryList.isEmpty()) {
                outcomeMessage = Message.INFO_NO_SEARCH_RESULT;
            }
        } catch (CountryBusinessException ex) {
            matchedCountryList = new ArrayList<>();
            outcomeMessage = ex.getMessage();
        }

        // Update view via setters and render exactly once.
        this.countryView.setCountryResponseList(matchedCountryList);
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }

    /**
     * Retrieves all countries sorted ascending by name and renders once.
     */
    public void handleDisplaySortedCountries() {
        List<CountryResponseDTO> sortedCountryList =
                this.countryService.getSortedCountryListByName();
        String outcomeMessage = "";

        // Prepare empty-list notice when no countries exist to sort.
        if (sortedCountryList.isEmpty()) {
            outcomeMessage = Message.INFO_EMPTY_LIST;
        }

        // Update view via setters and render exactly once.
        this.countryView.setCountryResponseList(sortedCountryList);
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }
}
