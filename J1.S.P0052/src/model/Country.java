package model;

import constants.Constants;
import java.util.Locale;

public class Country {

    private String countryCode;
    private String countryName;
    private double totalArea;

    /**
     * Khoi tao Country voi cac thuoc tinh mac dinh rong.
     */
    public Country() {
        // Gan gia tri trang thai mac dinh cho quoc gia.
        this.countryCode = "";
        this.countryName = "";
        this.totalArea = 0.0;
    }

    /**
     * Khoi tao Country voi ma, ten va tong dien tich cu the.
     */
    public Country(String newCountryCode, String newCountryName, double newTotalArea) {
        // Khoi tao cac truong co ban cua quoc gia tu tham so constructor.
        this.countryCode = newCountryCode;
        this.countryName = newCountryName;
        this.totalArea = newTotalArea;
    }

    /**
     * Tra ve ma quoc gia.
     */
    public String getCountryCode() {
        // Tra ve ma quoc gia da luu.
        return this.countryCode;
    }

    /**
     * Cap nhat ma quoc gia.
     */
    public void setCountryCode(String newCountryCode) {
        // Gan ma quoc gia moi.
        this.countryCode = newCountryCode;
    }

    /**
     * Tra ve ten quoc gia.
     */
    public String getCountryName() {
        // Tra ve ten quoc gia da luu.
        return this.countryName;
    }

    /**
     * Cap nhat ten quoc gia.
     */
    public void setCountryName(String newCountryName) {
        // Gan ten quoc gia moi.
        this.countryName = newCountryName;
    }

    /**
     * Tra ve tong dien tich cua quoc gia.
     */
    public double getTotalArea() {
        // Tra ve gia tri tong dien tich da luu.
        return this.totalArea;
    }

    /**
     * Cap nhat tong dien tich cua quoc gia.
     */
    public void setTotalArea(double newTotalArea) {
        // Gan gia tri tong dien tich moi.
        this.totalArea = newTotalArea;
    }

    /**
     * Dinh dang cac thuoc tinh co ban cua quoc gia theo cot thang hang.
     */
    @Override
    public String toString() {
        String formattedLine = "";

        // Dinh dang ma, ten va tong dien tich theo ky hieu thap phan US.
        formattedLine = String.format(
                Locale.US,
                Constants.BASE_ROW_FORMAT,
                this.countryCode,
                this.countryName,
                this.totalArea);
        return formattedLine;
    }
}
