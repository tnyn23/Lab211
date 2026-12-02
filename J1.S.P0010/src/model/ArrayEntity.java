package model;

public class ArrayEntity {

    private int [] numberArray = new int [0];

    /**
     * Constructs an empty ArrayEntity instance.
     */
    public ArrayEntity() {
    }

    /**
     * Returns the stored integer array.
     */
    public int [] getNumberArray() {
        return this.numberArray;
    }

    /**
     * Updates the stored integer array.
     */
    public void setNumberArray(int [] newNumberArray) {
        // Store incoming array reference in the entity.
        this.numberArray = newNumberArray;
    }
}
