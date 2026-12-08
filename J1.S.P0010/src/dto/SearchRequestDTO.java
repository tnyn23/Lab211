package dto;

public class SearchRequestDTO {

    private final int arraySize;
    private final int searchValue;

    // Khoi tao yeu cau sinh mang va gia tri can tim kiem
    public SearchRequestDTO(int newArraySize, int newSearchValue) {
        this.arraySize = newArraySize;
        this.searchValue = newSearchValue;
    }

    // Lay kich thuoc mang can sinh
    public int getArraySize() {
        return this.arraySize;
    }

    // Lay gia tri so nguyen can tim
    public int getSearchValue() {
        return this.searchValue;
    }
}
