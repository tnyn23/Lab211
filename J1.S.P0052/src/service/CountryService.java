package service;

import constants.Constants;
import constants.Message;
import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import exception.CountryBusinessException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import model.EastAsiaCountries;
import repository.ICountryRepository;

public class CountryService implements ICountryService {

    private final ICountryRepository countryRepository;

    /**
     * Khoi tao CountryService voi phu thuoc repository bat buoc.
     */
    public CountryService(ICountryRepository newCountryRepository) {
        // Luu tham chieu repository duoc tiem vao.
        this.countryRepository = newCountryRepository;
    }

    /**
     * Kiem tra gioi han, tinh duy nhat va quy tac truong truoc khi luu quoc gia moi.
     */
    @Override
    public void addCountry(CountryRequestDTO requestDto) throws CountryBusinessException {
        String trimmedCode = "";
        String trimmedName = "";
        String trimmedTerrain = "";
        double areaValue = 0.0;
        StringBuilder errorBuilder = new StringBuilder();
        EastAsiaCountries newCountry = null;

        // Chan du lieu yeu cau bi null.
        if (requestDto == null) {
            throw new CountryBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Ap dung gioi han toi da 11 quoc gia Dong A.
        if (this.countryRepository.countCountries() >= Constants.MAX_COUNTRIES) {
            throw new CountryBusinessException(Message.ERROR_MAX_COUNTRIES);
        }

        // Kiem tra cac truong chuoi khong rong va dien tich lon hon 0.
        trimmedCode = this.requireNonEmptyField(requestDto.getCountryCode());
        trimmedName = this.requireNonEmptyField(requestDto.getCountryName());
        trimmedTerrain = this.requireNonEmptyField(requestDto.getCountryTerrain());
        areaValue = requestDto.getTotalArea();

        if ((areaValue <= Constants.MIN_TOTAL_AREA)
                || Double.isNaN(areaValue)
                || Double.isInfinite(areaValue)) {
            throw new CountryBusinessException(Message.ERROR_POSITIVE_AREA);
        }

        // Ngan trung ma quoc gia khong phan biet hoa thuong.
        if (this.countryRepository.existsByCodeIgnoreCase(trimmedCode)) {
            errorBuilder.append(Message.ERROR_DUPLICATE_CODE);
            errorBuilder.append(trimmedCode);
            throw new CountryBusinessException(errorBuilder.toString());
        }

        // Khoi tao doi tuong model va luu thong qua repository.
        newCountry = new EastAsiaCountries(
                trimmedCode,
                trimmedName,
                areaValue,
                trimmedTerrain);
        this.countryRepository.saveCountry(newCountry);
    }

    /**
     * Lay tat ca quoc gia da luu theo thu tu nhap duoi dang danh sach ResponseDTO.
     */
    @Override
    public List<CountryResponseDTO> getAllCountryList() {
        List<EastAsiaCountries> storedCountryList = this.countryRepository.findAllCountryList();
        List<CountryResponseDTO> responseList = this.convertToResponseList(storedCountryList);

        // Tra ve danh sach DTO giu nguyen thu tu nhap trong repository.
        return responseList;
    }

    /**
     * Tim kiem quoc gia theo ten chua tu khoa khong phan biet hoa thuong.
     */
    @Override
    public List<CountryResponseDTO> searchCountryListByName(String rawKeyword)
            throws CountryBusinessException {
        String normalizedKeyword = "";
        List<EastAsiaCountries> storedCountryList = null;
        List<EastAsiaCountries> matchedCountryList = new ArrayList<>();
        List<CountryResponseDTO> responseList = null;

        // Kiem tra tu khoa tim kiem khong null hoac rong.
        normalizedKeyword = this.requireNonEmptyField(rawKeyword).toLowerCase(Locale.ROOT);
        storedCountryList = this.countryRepository.findAllCountryList();

        // Loc cac quoc gia co ten chua tu khoa da chuan hoa.
        for (EastAsiaCountries currentCountry : storedCountryList) {
            String normalizedName = currentCountry.getCountryName().toLowerCase(Locale.ROOT);

            if (normalizedName.contains(normalizedKeyword)) {
                matchedCountryList.add(currentCountry);
            }
        }

        responseList = this.convertToResponseList(matchedCountryList);
        return responseList;
    }

    /**
     * Tra ve tat ca quoc gia sap xep tang dan theo ten ma khong doi thu tu goc.
     */
    @Override
    public List<CountryResponseDTO> getSortedCountryListByName() {
        List<EastAsiaCountries> sortedCountryList = this.countryRepository.findAllCountryList();
        List<CountryResponseDTO> responseList = null;

        // Sap xep ban sao phong ve theo Comparable cua EastAsiaCountries.
        Collections.sort(sortedCountryList);
        responseList = this.convertToResponseList(sortedCountryList);
        return responseList;
    }

    /**
     * Dam bao truong chuoi bat buoc khong null hay rong va tra ve chuoi da cat khoang trang.
     */
    private String requireNonEmptyField(String rawField) throws CountryBusinessException {
        String trimmedField = "";

        // Tu choi chuoi bi null hoac chi gom khoang trang.
        if ((rawField == null) || rawField.trim().isEmpty()) {
            throw new CountryBusinessException(Message.ERROR_EMPTY);
        }

        trimmedField = rawField.trim();
        return trimmedField;
    }

    /**
     * Chuyen danh sach entity EastAsiaCountries sang danh sach CountryResponseDTO.
     */
    private List<CountryResponseDTO> convertToResponseList(
            List<EastAsiaCountries> sourceCountryList) {
        List<CountryResponseDTO> responseList = new ArrayList<>();

        // Anh xa tung doi tuong model sang ResponseDTO tach biet.
        for (EastAsiaCountries currentCountry : sourceCountryList) {
            CountryResponseDTO responseDto = new CountryResponseDTO(
                    currentCountry.getCountryCode(),
                    currentCountry.getCountryName(),
                    currentCountry.getTotalArea(),
                    currentCountry.getCountryTerrain());
            responseList.add(responseDto);
        }

        return responseList;
    }
}
