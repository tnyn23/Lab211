package model;

import java.util.Arrays;

public class ArrayEntity {

    private int [] numberArray = new int [0];

    // Khoi tao ArrayEntity voi mang rong mac dinh
    public ArrayEntity() {
    }

    // Lay ban sao mang so nguyen
    public int [] getNumberArray() {
        return Arrays.copyOf(this.numberArray, this.numberArray.length);
    }

    // Luu ban sao mang so nguyen moi
    public void setNumberArray(int [] newNumberArray) {
        this.numberArray = Arrays.copyOf(newNumberArray, newNumberArray.length);
    }
}
