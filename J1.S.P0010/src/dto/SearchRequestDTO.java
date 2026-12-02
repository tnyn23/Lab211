package dto;

public class SearchRequestDTO {

    private int arraySize = 0;
    private int searchValue = 0;

    /**
     * Khoi tao mot doi tuong SearchRequestDTO rong.
     */
    public SearchRequestDTO() {
    }

    /**
     * Tra ve kich thuoc mang nguoi dung yeu cau.
     */
    public int getArraySize() {
        return this.arraySize;
    }

    /**
     * Gan kich thuoc mang cho request DTO.
     */
    public void setArraySize(int newArraySize) {
        // Gan kich thuoc mang da kiem tra hop le vao request DTO.
        this.arraySize = newArraySize;
    }

    /**
     * Tra ve gia tri so nguyen can tim kiem.
     */
    public int getSearchValue() {
        return this.searchValue;
    }

    /**
     * Gan gia tri so nguyen can tim kiem cho request DTO.
     */
    public void setSearchValue(int newSearchValue) {
        // Gan gia tri tim kiem da kiem tra hop le vao request DTO.
        this.searchValue = newSearchValue;
    }
}
