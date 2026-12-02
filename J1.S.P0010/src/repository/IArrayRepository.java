package repository;

public interface IArrayRepository {

    /**
     * Saves the generated integer array inside the repository.
     */
    void saveNumberArray(int [] newNumberArray);

    /**
     * Retrieves a copy of the stored integer array.
     */
    int [] findNumberArray();
}
