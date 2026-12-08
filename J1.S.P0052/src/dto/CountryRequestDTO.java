package dto;

public class CountryRequestDTO {

    private String code = "";
    private String name = "";
    private double area = 0.0;
    private String terrain = "";

    // Khoi tao CountryRequestDTO rong
    public CountryRequestDTO() {
    }

    // Lay ma quoc gia
    public String getCode() {
        return this.code;
    }

    // Gan ma quoc gia
    public void setCode(String newCode) {
        this.code = newCode;
    }

    // Lay ten quoc gia hoac tu khoa tim kiem
    public String getName() {
        return this.name;
    }

    // Gan ten quoc gia hoac tu khoa tim kiem
    public void setName(String newName) {
        this.name = newName;
    }

    // Lay tong dien tich
    public double getArea() {
        return this.area;
    }

    // Gan tong dien tich
    public void setArea(double newArea) {
        this.area = newArea;
    }

    // Lay dia hinh quoc gia
    public String getTerrain() {
        return this.terrain;
    }

    // Gan dia hinh quoc gia
    public void setTerrain(String newTerrain) {
        this.terrain = newTerrain;
    }
}
