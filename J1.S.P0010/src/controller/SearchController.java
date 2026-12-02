package controller;

import dto.SearchRequestDTO;
import dto.SearchResponseDTO;
import repository.ArrayRepository;
import service.ISearchService;
import service.SearchService;
import view.SearchView;

public class SearchController {

    private final ISearchService searchService;
    private final SearchView searchView;

    /**
     * Constructs SearchController with default Repository, Service, and View.
     */
    public SearchController() {
        this(new SearchService(new ArrayRepository()), new SearchView());
    }

    /**
     * Constructs SearchController with injected Service and View dependencies.
     */
    public SearchController(ISearchService newSearchService, SearchView newSearchView) {
        // Store injected service and view instances.
        this.searchService = newSearchService;
        this.searchView = newSearchView;
    }

    /**
     * Runs array generation, Linear Search, and single-pass view rendering.
     */
    public void processLinearSearch(SearchRequestDTO requestDto) {
        SearchResponseDTO responseDto = null;

        // Delegate search workflow to service and receive response DTO.
        responseDto = this.searchService.processSearch(requestDto);

        // Pass response DTO to view attribute and render exactly once.
        this.searchView.setResponseDto(responseDto);
        this.searchView.render();
    }
}
