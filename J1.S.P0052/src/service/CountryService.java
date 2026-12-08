package service;

import constants.Constants;
import constants.Message;
import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import model.EastAsiaCountries;
import repository.CountryRepository;
import repository.ICountryRepository;

public class CountryService {

    // Phu thuoc vao interface ICountryRepository (D trong SOLID)
    private final ICountryRepository countryRepository;

    // Khoi tao CountryService voi CountryRepository mac dinh
    public CountryService() {
        this.countryRepository = new CountryRepository();
    }

    // Kiem tra gioi han 11 nuoc, trung ma va luu quoc gia moi
    public void addCountry(CountryRequestDTO dto) throws Exception {
        // Chan nhap vuot qua 11 quoc gia Dong A
        if (this.countryRepository.count() >= Constants.MAX_COUNTRIES) {
            throw new Exception(Message.MAX_LIMIT);
        }

        // Chan trung ma quoc gia khong phan biet hoa thuong
        if (this.countryRepository.existsByCode(dto.getCode())) {
            throw new Exception(Message.DUPLICATE_CODE);
        }

        this.countryRepository.save(new EastAsiaCountries(
                dto.getCode(),
                dto.getName(),
                dto.getArea(),
                dto.getTerrain()
        ));
    }

    // Lay quoc gia vua moi nhap gan nhat
    public List<CountryResponseDTO> getRecentList() throws Exception {
        List<EastAsiaCountries> storedList = null;
        EastAsiaCountries latest = null;
        List<CountryResponseDTO> resultList = new ArrayList<>();

        // Bao loi neu chua nhap quoc gia nao
        if (this.countryRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        storedList = this.countryRepository.findAll();
        latest = storedList.get(storedList.size() - 1);
        resultList.add(this.toResponseDto(latest));
        return resultList;
    }

    // Tim kiem quoc gia theo ten khong phan biet hoa thuong
    public List<CountryResponseDTO> searchByName(CountryRequestDTO dto)
            throws Exception {
        List<CountryResponseDTO> resultList = new ArrayList<>();
        String keyword = dto.getName().toLowerCase(Locale.ROOT);

        // Bao loi neu chua nhap quoc gia nao
        if (this.countryRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        // Loc cac quoc gia co ten chua tu khoa tim kiem
        for (EastAsiaCountries item : this.countryRepository.findAll()) {
            String lowerName = item.getCountryName().toLowerCase(Locale.ROOT);

            // Chuyen sang ResponseDTO khi ten quoc gia khop tu khoa
            if (lowerName.contains(keyword)) {
                resultList.add(this.toResponseDto(item));
            }
        }

        // Bao loi neu khong tim thay quoc gia nao phu hop
        if (resultList.isEmpty()) {
            throw new Exception(Message.COUNTRY_NOT_FOUND);
        }

        return resultList;
    }

    // Lay danh sach tat ca quoc gia sap xep tang dan theo ten
    public List<CountryResponseDTO> getSortedList() throws Exception {
        List<EastAsiaCountries> copyList = null;
        List<CountryResponseDTO> resultList = new ArrayList<>();

        // Bao loi neu chua nhap quoc gia nao
        if (this.countryRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        copyList = this.countryRepository.findAll();
        Collections.sort(copyList);

        // Chuyen danh sach da sap xep sang ResponseDTO
        for (EastAsiaCountries item : copyList) {
            resultList.add(this.toResponseDto(item));
        }

        return resultList;
    }

    // Chuyen mot doi tuong EastAsiaCountries sang CountryResponseDTO
    private CountryResponseDTO toResponseDto(EastAsiaCountries item) {
        return new CountryResponseDTO(
                item.getCountryCode(),
                item.getCountryName(),
                item.getTotalArea(),
                item.getCountryTerrain()
        );
    }
}
