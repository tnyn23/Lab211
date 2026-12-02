package model;

import java.util.Arrays;

public class ArrayEntity {

    private int [] numberArray = new int [0];

    /**
     * Constructs an empty ArrayEntity instance.
     */
    public ArrayEntity() {
    }

    /**
     * Returns a copy of the stored integer array.
     */
    public int [] getNumberArray() {
        // Return a defensive copy to preserve encapsulation.
        return Arrays.copyOf(this.numberArray, this.numberArray.length);
    }

    /**
     * Updates the stored integer array with a defensive copy.
     */
    public void setNumberArray(int [] newNumberArray) {
        // Store an empty array when input is null, otherwise copy elements.
        if (newNumberArray == null) {
            this.numberArray = new int [0];
        } else {
            this.numberArray = Arrays.copyOf(newNumberArray, newNumberArray.length);
        }
    }

    /**
     * Formats the stored integer array as a bracketed string.
     */
    @Override
    public String toString() {
        StringBuilder textBuilder = new StringBuilder();

        // Append opening bracket before array elements.
        textBuilder.append("[");

        // Append each element separated by a comma and space.
        for (int index = 0; index < this.numberArray.length; index++) {
            textBuilder.append(this.numberArray[index]);

            // Insert separator between adjacent elements.
            if (index < (this.numberArray.length - 1)) {
                textBuilder.append(", ");
            }
        }

        // Append closing bracket.
        textBuilder.append("]");

        return textBuilder.toString();
    }
}
