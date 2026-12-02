package repository;

public interface IArrayRepository {

    /**
     * Luu mang so nguyen da sinh vao repository.
     */
    void saveNumberArray(int [] newNumberArray);

    /**
     * Lay ban sao cua mang so nguyen dang luu tru.
     */
    int [] findNumberArray();
}
