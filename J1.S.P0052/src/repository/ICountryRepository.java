package repository;

import java.util.List;
import model.EastAsiaCountries;

public interface ICountryRepository {

    // Luu quoc gia moi vao danh sach
    void save(EastAsiaCountries country);

    // Kiem tra ma quoc gia da ton tai hay chua
    boolean existsByCode(String countryCode);

    // Kiem tra kho du lieu co dang rong khong
    boolean isEmpty();

    // Dem so luong quoc gia hien co
    int count();

    // Lay ban sao danh sach toan bo quoc gia theo thu tu nhap
    List<EastAsiaCountries> findAll();
}
