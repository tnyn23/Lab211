package model;

public class Country {

    private final String countryCode;
    private final String countryName;
    private final double totalArea;

    // Khoi tao doi tuong lop cha Country voi ma, ten va dien tich
    public Country(String newCode, String newName, double newArea) {
        this.countryCode = newCode;
        this.countryName = newName;
        this.totalArea = newArea;
    }

    // Lay ma quoc gia
    public String getCountryCode() {
        return this.countryCode;
    }

    // Lay ten quoc gia
    public String getCountryName() {
        return this.countryName;
    }

    // Lay tong dien tich quoc gia
    public double getTotalArea() {
        return this.totalArea;
    }
}
