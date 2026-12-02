package dto;

import constants.Constants;
import java.util.Arrays;

public class SearchResponseDTO {

    private int [] numberArray = new int [0];
    private int searchValue = 0;
    private int foundIndex = Constants.NOT_FOUND_INDEX;

    /**
     * Constructs a SearchResponseDTO with the generated array and search outcome.
     */
    public SearchResponseDTO(int [] newNumberArray, int newSearchValue,
            int newFoundIndex) {
        // Store defensive copy of array along with search value and index.
        if (newNumberArray == null) {
            this.numberArray = new int [0];
        } else {
            this.numberArray = Arrays.copyOf(newNumberArray, newNumberArray.length);
        }

        this.searchValue = newSearchValue;
        this.foundIndex = newFoundIndex;
    }

    /**
     * Returns a copy of the searched integer array.
     */
    public int [] getNumberArray() {
        // Return a defensive copy of the array.
        return Arrays.copyOf(this.numberArray, this.numberArray.length);
    }

    /**
     * Returns the integer value that was searched for.
     */
    public int getSearchValue() {
        return this.searchValue;
    }

    /**
     * Returns the first matching index, or Constants.NOT_FOUND_INDEX if absent.
     */
    public int getFoundIndex() {
        return this.foundIndex;
    }
}
