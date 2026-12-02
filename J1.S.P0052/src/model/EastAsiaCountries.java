package model;

import constants.Constants;
import java.util.Locale;

public class EastAsiaCountries extends Country implements Comparable<EastAsiaCountries> {

    private String countryTerrain;

    /**
     * Khoi tao EastAsiaCountries voi cac thuoc tinh mac dinh rong.
     */
    public EastAsiaCountries() {
        // Goi constructor lop cha Country de khoi tao cac truong co ban.
        super();
        this.countryTerrain = "";
    }

    /**
     * Khoi tao EastAsiaCountries voi ma, ten, dien tich va dia hinh.
     */
    public EastAsiaCountries(
            String newCountryCode,
            String newCountryName,
            double newTotalArea,
            String newCountryTerrain) {
        // Khoi tao cac thuoc tinh ke thua va truong dia hinh Dong A.
        super(newCountryCode, newCountryName, newTotalArea);
        this.countryTerrain = newCountryTerrain;
    }

    /**
     * Tra ve mo ta dia hinh cua quoc gia.
     */
    public String getCountryTerrain() {
        // Tra ve dia hinh quoc gia da luu.
        return this.countryTerrain;
    }

    /**
     * Cap nhat mo ta dia hinh cua quoc gia.
     */
    public void setCountryTerrain(String newCountryTerrain) {
        // Gan dia hinh quoc gia moi.
        this.countryTerrain = newCountryTerrain;
    }

    /**
     * So sanh hai quoc gia tang dan theo ten (khong phan biet hoa thuong), sau do theo ma.
     */
    @Override
    public int compareTo(EastAsiaCountries otherCountry) {
        int nameComparison = 0;

        // So sanh ten quoc gia khong phan biet hoa thuong truoc.
        nameComparison = this.getCountryName()
                .compareToIgnoreCase(otherCountry.getCountryName());

        if (nameComparison != 0) {
            return nameComparison;
        }

        // Phan dinh thu tu on dinh theo ma quoc gia khi trung ten.
        return this.getCountryCode().compareToIgnoreCase(otherCountry.getCountryCode());
    }

    /**
     * Dinh dang tat ca cac cot thong tin quoc gia Dong A bao gom dia hinh.
     */
    @Override
    public String toString() {
        String formattedLine = "";

        // Dinh dang ma, ten, tong dien tich va dia hinh theo mau bang chung.
        formattedLine = String.format(
                Locale.US,
                Constants.TABLE_ROW_FORMAT,
                this.getCountryCode(),
                this.getCountryName(),
                this.getTotalArea(),
                this.countryTerrain);
        return formattedLine;
    }
}
