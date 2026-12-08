package controller;

import constants.Message;
import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import java.util.List;
import service.CountryService;
import view.CountryView;

public class CountryController {

    private final CountryService service = new CountryService();
    private final CountryView view = new CountryView();

    // Khoi tao CountryController mac dinh
    public CountryController() {
    }

    // Them quoc gia moi va hien thi thong bao thanh cong 1 lan
    public void addCountry(CountryRequestDTO dto) throws Exception {
        this.service.addCountry(dto);
        this.view.setMessage(Message.ADD_SUCCESS);
        this.view.display();
    }

    // Hien thi quoc gia vua nhap gan nhat
    public void displayRecentCountry() throws Exception {
        List<CountryResponseDTO> recentList = this.service.getRecentList();

        this.view.setDataList(recentList);
        this.view.display();
    }

    // Tim kiem va hien thi cac quoc gia khop ten
    public void searchCountry(CountryRequestDTO dto) throws Exception {
        List<CountryResponseDTO> foundList = this.service.searchByName(dto);

        this.view.setDataList(foundList);
        this.view.display();
    }

    // Hien thi danh sach quoc gia sap xep tang dan theo ten
    public void displaySortedCountries() throws Exception {
        List<CountryResponseDTO> sortedList = this.service.getSortedList();

        this.view.setDataList(sortedList);
        this.view.display();
    }
}
