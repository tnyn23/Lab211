package dto;

import java.util.Arrays;

public class SearchResponseDTO {

    private final int [] numberArray;
    private final int searchValue;
    private final int foundIndex;

    // Khoi tao du lieu ket qua tim kiem tra ve cho View
    public SearchResponseDTO(
            int [] newNumberArray,
            int newSearchValue,
            int newFoundIndex
    ) {
        this.numberArray = Arrays.copyOf(newNumberArray, newNumberArray.length);
        this.searchValue = newSearchValue;
        this.foundIndex = newFoundIndex;
    }

    // Lay ban sao mang so nguyen da tim kiem
    public int [] getNumberArray() {
        return Arrays.copyOf(this.numberArray, this.numberArray.length);
    }

    // Lay gia tri da tim kiem
    public int getSearchValue() {
        return this.searchValue;
    }

    // Lay vi tri tim thay dau tien hoac -1
    public int getFoundIndex() {
        return this.foundIndex;
    }
}
