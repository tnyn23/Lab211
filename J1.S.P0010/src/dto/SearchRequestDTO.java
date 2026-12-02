package dto;

public class SearchRequestDTO {

    private int arraySize = 0;
    private int searchValue = 0;

    /**
     * Constructs an empty SearchRequestDTO instance.
     */
    public SearchRequestDTO() {
    }

    /**
     * Returns the requested array size.
     */
    public int getArraySize() {
        return this.arraySize;
    }

    /**
     * Sets the requested array size.
     */
    public void setArraySize(int newArraySize) {
        // Assign validated array size to request DTO.
        this.arraySize = newArraySize;
    }

    /**
     * Returns the target integer value to search for.
     */
    public int getSearchValue() {
        return this.searchValue;
    }

    /**
     * Sets the target integer value to search for.
     */
    public void setSearchValue(int newSearchValue) {
        // Assign validated search value to request DTO.
        this.searchValue = newSearchValue;
    }
}
