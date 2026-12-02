package repository;

import java.util.List;
import model.EastAsiaCountries;

public interface ICountryRepository {

    /**
     * Luu mot ban ghi quoc gia Dong A vao repository.
     */
    void saveCountry(EastAsiaCountries newCountry);

    /**
     * Tra ve tat ca quoc gia Dong A da luu theo thu tu nhap.
     */
    List<EastAsiaCountries> findAllCountryList();

    /**
     * Kiem tra ma quoc gia co bi trung khong phan biet hoa thuong hay khong.
     */
    boolean existsByCodeIgnoreCase(String targetCode);

    /**
     * Tra ve tong so luong quoc gia da luu tru.
     */
    int countCountries();
}
