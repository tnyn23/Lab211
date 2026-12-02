package service;

import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import exception.CountryBusinessException;
import java.util.List;

public interface ICountryService {

    /**
     * Kiem tra quy tac nghiep vu va luu mot quoc gia Dong A moi.
     */
    void addCountry(CountryRequestDTO requestDto) throws CountryBusinessException;

    /**
     * Lay tat ca quoc gia da nhap theo thu tu ban dau.
     */
    List<CountryResponseDTO> getAllCountryList();

    /**
     * Tim kiem cac quoc gia co ten chua tu khoa khong phan biet hoa thuong.
     */
    List<CountryResponseDTO> searchCountryListByName(String rawKeyword)
            throws CountryBusinessException;

    /**
     * Tra ve danh sach quoc gia sap xep tang dan theo ten ma khong doi thu tu goc.
     */
    List<CountryResponseDTO> getSortedCountryListByName();
}
