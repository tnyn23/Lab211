package controller;

import dto.SearchRequestDTO;
import dto.SearchResponseDTO;
import service.SearchService;
import view.SearchView;

public class SearchController {

    private final SearchService service = new SearchService();
    private final SearchView view = new SearchView();

    // Khoi tao SearchController mac dinh
    public SearchController() {
    }

    // Dieu phoi sinh mang, tim kiem va hien thi ket qua 1 lan qua View
    public void search(SearchRequestDTO dto) {
        SearchResponseDTO response = this.service.executeSearch(dto);

        this.view.setResponseDto(response);
        this.view.display();
    }
}
