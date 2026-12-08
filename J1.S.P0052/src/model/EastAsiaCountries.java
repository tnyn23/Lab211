package model;

public class EastAsiaCountries extends Country
        implements Comparable<EastAsiaCountries> {

    private final String countryTerrain;

    // Khoi tao EastAsiaCountries ke thua Country va bo sung dia hinh
    public EastAsiaCountries(
            String newCode,
            String newName,
            double newArea,
            String newTerrain
    ) {
        super(newCode, newName, newArea);
        this.countryTerrain = newTerrain;
    }

    // Lay mo ta dia hinh quoc gia Dong A
    public String getCountryTerrain() {
        return this.countryTerrain;
    }

    // So sanh hai quoc gia tang dan theo ten khong phan biet hoa thuong
    @Override
    public int compareTo(EastAsiaCountries otherCountry) {
        return this.getCountryName()
                .compareToIgnoreCase(otherCountry.getCountryName());
    }
}
