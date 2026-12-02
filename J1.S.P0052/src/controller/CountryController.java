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
     * Khoi tao CountryController voi service, repository va view mac dinh.
     */
    public CountryController() {
        // Gan cac phu thuoc service va view mac dinh cho luong chay doc lap.
        this.countryService = new CountryService(new CountryRepository());
        this.countryView = new CountryView();
    }

    /**
     * Khoi tao CountryController voi service va view truyen tu ben ngoai.
     */
    public CountryController(ICountryService newCountryService, CountryView newCountryView) {
        // Luu cac doi tuong service va view duoc tiem tu ben ngoai.
        this.countryService = newCountryService;
        this.countryView = newCountryView;
    }

    /**
     * Xu ly them quoc gia moi va hien thi thong bao ket qua mot lan.
     */
    public void handleAddCountry(CountryRequestDTO inputDto) {
        String outcomeMessage = "";

        // Chuyen nghiep vu them quoc gia cho service va bat ket qua kiem tra.
        try {
            this.countryService.addCountry(inputDto);
            outcomeMessage = Message.SUCCESS_ADD_COUNTRY;
        } catch (CountryBusinessException ex) {
            outcomeMessage = ex.getMessage();
        }

        // Cap nhat du lieu cho view qua setter va hien thi duy nhat mot lan.
        this.countryView.setCountryResponseList(new ArrayList<>());
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }

    /**
     * Lay tat ca quoc gia theo thu tu nhap va hien thi mot lan.
     */
    public void handleDisplayAllCountries() {
        List<CountryResponseDTO> countryList = this.countryService.getAllCountryList();
        String outcomeMessage = "";

        // Chuan bi thong bao danh sach rong khi chua co quoc gia nao.
        if (countryList.isEmpty()) {
            outcomeMessage = Message.INFO_EMPTY_LIST;
        }

        // Cap nhat du lieu cho view qua setter va hien thi duy nhat mot lan.
        this.countryView.setCountryResponseList(countryList);
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }

    /**
     * Tim quoc gia theo tu khoa ten va hien thi ket qua hoac thong bao mot lan.
     */
    public void handleSearchCountryByName(CountryRequestDTO inputDto) {
        List<CountryResponseDTO> matchedCountryList = new ArrayList<>();
        String outcomeMessage = "";
        String keyword = "";

        // Trich xuat tu khoa tim kiem an toan khi request DTO khac null.
        if (inputDto != null) {
            keyword = inputDto.getSearchKeyword();
        }

        // Thuc hien tim kiem va anh xa ket qua rong hoac loi nghiep vu sang thong bao.
        try {
            matchedCountryList = this.countryService.searchCountryListByName(keyword);

            if (matchedCountryList.isEmpty()) {
                outcomeMessage = Message.INFO_NO_SEARCH_RESULT;
            }
        } catch (CountryBusinessException ex) {
            matchedCountryList = new ArrayList<>();
            outcomeMessage = ex.getMessage();
        }

        // Cap nhat du lieu cho view qua setter va hien thi duy nhat mot lan.
        this.countryView.setCountryResponseList(matchedCountryList);
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }

    /**
     * Lay danh sach quoc gia sap xep tang dan theo ten va hien thi mot lan.
     */
    public void handleDisplaySortedCountries() {
        List<CountryResponseDTO> sortedCountryList =
                this.countryService.getSortedCountryListByName();
        String outcomeMessage = "";

        // Chuan bi thong bao danh sach rong khi chua co du lieu de sap xep.
        if (sortedCountryList.isEmpty()) {
            outcomeMessage = Message.INFO_EMPTY_LIST;
        }

        // Cap nhat du lieu cho view qua setter va hien thi duy nhat mot lan.
        this.countryView.setCountryResponseList(sortedCountryList);
        this.countryView.setStatusMessage(outcomeMessage);
        this.countryView.render();
    }
}
