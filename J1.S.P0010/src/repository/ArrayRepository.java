package repository;

import model.ArrayEntity;

public class ArrayRepository implements IArrayRepository {

    private final ArrayEntity arrayEntity = new ArrayEntity();

    /**
     * Luu mang so nguyen duoc truyen vao ben trong ArrayEntity.
     */
    @Override
    public void saveNumberArray(int [] newNumberArray) {
        // Uy quyen viec sao chep va luu tru an toan cho ArrayEntity.
        this.arrayEntity.setNumberArray(newNumberArray);
    }

    /**
     * Tra ve ban sao cua mang so nguyen luu trong ArrayEntity.
     */
    @Override
    public int [] findNumberArray() {
        // Tra ve ban sao mang tu thuc the model.
        return this.arrayEntity.getNumberArray();
    }
}
