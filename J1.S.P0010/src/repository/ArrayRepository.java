package repository;

import model.ArrayEntity;

public class ArrayRepository implements IArrayRepository {

    private final ArrayEntity arrayEntity = new ArrayEntity();

    /**
     * Stores the provided integer array inside the underlying ArrayEntity.
     */
    @Override
    public void saveNumberArray(int [] newNumberArray) {
        // Delegate defensive storage to ArrayEntity.
        this.arrayEntity.setNumberArray(newNumberArray);
    }

    /**
     * Returns a copy of the integer array stored in ArrayEntity.
     */
    @Override
    public int [] findNumberArray() {
        // Return defensive copy from the model entity.
        return this.arrayEntity.getNumberArray();
    }
}
