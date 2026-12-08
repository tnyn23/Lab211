package repository;

import model.ArrayEntity;

public class ArrayRepository implements IArrayRepository {

    private final ArrayEntity entity = new ArrayEntity();

    // Khoi tao kho luu tru ArrayRepository
    public ArrayRepository() {
    }

    // Luu mang so nguyen vao doi tuong ArrayEntity
    @Override
    public void save(int [] newNumberArray) {
        this.entity.setNumberArray(newNumberArray);
    }

    // Lay mang so nguyen dang luu trong ArrayEntity
    @Override
    public int [] findArray() {
        return this.entity.getNumberArray();
    }
}
