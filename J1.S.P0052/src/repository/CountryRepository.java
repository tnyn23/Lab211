package repository;

import java.util.ArrayList;
import java.util.List;
import model.EastAsiaCountries;

public class CountryRepository implements ICountryRepository {

    private final List<EastAsiaCountries> countryList;

    /**
     * Khoi tao CountryRepository voi danh sach trong bo nho rong.
     */
    public CountryRepository() {
        // Khoi tao danh sach luu tru quoc gia trong bo nho.
        this.countryList = new ArrayList<>();
    }

    /**
     * Them mot quoc gia moi vao cuoi danh sach repository.
     */
    @Override
    public void saveCountry(EastAsiaCountries newCountry) {
        // Chi luu ban ghi khi doi tuong quoc gia khac null.
        if (newCountry != null) {
            this.countryList.add(newCountry);
        }
    }

    /**
     * Tra ve ban sao phong ve cua tat ca quoc gia da luu.
     */
    @Override
    public List<EastAsiaCountries> findAllCountryList() {
        List<EastAsiaCountries> copiedCountryList = new ArrayList<>(this.countryList);

        // Tra ve ban sao de ben goi khong lam thay doi thu tu goc trong repository.
        return copiedCountryList;
    }

    /**
     * Tra ve true neu co quoc gia trung ma khong phan biet hoa thuong.
     */
    @Override
    public boolean existsByCodeIgnoreCase(String targetCode) {
        // Tu choi ngay khi ma tim kiem bi null.
        if (targetCode == null) {
            return false;
        }

        // Duyet danh sach hien co de kiem tra ma khop khong phan biet hoa thuong.
        for (EastAsiaCountries currentCountry : this.countryList) {
            if (currentCountry.getCountryCode().equalsIgnoreCase(targetCode)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Tra ve so luong quoc gia hien dang luu tru.
     */
    @Override
    public int countCountries() {
        int totalCount = 0;

        // Lay kich thuoc hien tai cua danh sach.
        totalCount = this.countryList.size();
        return totalCount;
    }
}
