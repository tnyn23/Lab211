package repository;

import java.util.ArrayList;
import java.util.List;
import model.EastAsiaCountries;

public class CountryRepository implements ICountryRepository {

    private final List<EastAsiaCountries> countryList = new ArrayList<>();

    // Khoi tao kho luu tru CountryRepository
    public CountryRepository() {
    }

    // Them quoc gia moi vao cuoi danh sach de giu thu tu nhap
    @Override
    public void save(EastAsiaCountries country) {
        this.countryList.add(country);
    }

    // Kiem tra trung ma quoc gia khong phan biet hoa thuong
    @Override
    public boolean existsByCode(String countryCode) {
        // Duyet danh sach de doi chieu ma quoc gia
        for (EastAsiaCountries item : this.countryList) {

            // Tra ve true ngay khi tim thay ma trung
            if (item.getCountryCode().equalsIgnoreCase(countryCode)) {
                return true;
            }
        }

        return false;
    }

    // Kiem tra countryList co dang rong khong
    @Override
    public boolean isEmpty() {
        return this.countryList.isEmpty();
    }

    // Dem so luong quoc gia da luu
    @Override
    public int count() {
        return this.countryList.size();
    }

    // Tra ve ban sao danh sach quoc gia de bao ve thu tu goc
    @Override
    public List<EastAsiaCountries> findAll() {
        return new ArrayList<>(this.countryList);
    }
}
