package dto;

import constants.Constants;
import java.util.Arrays;

public class SearchResponseDTO {

    private int [] numberArray = new int [0];
    private int searchValue = 0;
    private int foundIndex = Constants.NOT_FOUND_INDEX;

    /**
     * Khoi tao SearchResponseDTO voi mang da sinh va ket qua tim kiem.
     */
    public SearchResponseDTO(int [] newNumberArray, int newSearchValue,
            int newFoundIndex) {
        // Luu ban sao mang cung gia tri tim kiem va chi so tim thay.
        if (newNumberArray == null) {
            this.numberArray = new int [0];
        } else {
            this.numberArray = Arrays.copyOf(newNumberArray, newNumberArray.length);
        }

        this.searchValue = newSearchValue;
        this.foundIndex = newFoundIndex;
    }

    /**
     * Tra ve ban sao cua mang so nguyen da tim kiem.
     */
    public int [] getNumberArray() {
        // Tra ve ban sao mang de bao ve du lieu noi bo.
        return Arrays.copyOf(this.numberArray, this.numberArray.length);
    }

    /**
     * Tra ve gia tri so nguyen da tim kiem.
     */
    public int getSearchValue() {
        return this.searchValue;
    }

    /**
     * Tra ve chi so khop dau tien, hoac Constants.NOT_FOUND_INDEX neu khong thay.
     */
    public int getFoundIndex() {
        return this.foundIndex;
    }
}
