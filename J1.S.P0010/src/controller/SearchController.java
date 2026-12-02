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
     * Khoi tao SearchController voi Repository, Service va View mac dinh.
     */
    public SearchController() {
        this(new SearchService(new ArrayRepository()), new SearchView());
    }

    /**
     * Khoi tao SearchController voi Service va View duoc truyen vao.
     */
    public SearchController(ISearchService newSearchService, SearchView newSearchView) {
        // Luu tham chieu service va view duoc truyen vao.
        this.searchService = newSearchService;
        this.searchView = newSearchView;
    }

    /**
     * Thuc hien tao mang, tim kiem tuyen tinh va hien thi ket qua mot lan.
     */
    public void processLinearSearch(SearchRequestDTO requestDto) {
        SearchResponseDTO responseDto = null;

        // Goi service thuc hien quy trinh tim kiem va nhan response DTO.
        responseDto = this.searchService.processSearch(requestDto);

        // Truyen response DTO qua thuoc tinh cua view va hien thi dung mot lan.
        this.searchView.setResponseDto(responseDto);
        this.searchView.render();
    }
}
