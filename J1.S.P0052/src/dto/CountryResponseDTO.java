package dto;

import constants.Constants;

public class CountryResponseDTO {

    private final String code;
    private final String name;
    private final double area;
    private final String terrain;

    // Khoi tao du lieu mot dong quoc gia tra ve cho View
    public CountryResponseDTO(
            String newCode,
            String newName,
            double newArea,
            String newTerrain
    ) {
        this.code = newCode;
        this.name = newName;
        this.area = newArea;
        this.terrain = newTerrain;
    }

    // Dinh dang quoc gia thanh mot dong trong bang hien thi
    @Override
    public String toString() {
        return String.format(
                Constants.ROW_FORMAT,
                this.code,
                this.name,
                this.area,
                this.terrain
        );
    }
}
