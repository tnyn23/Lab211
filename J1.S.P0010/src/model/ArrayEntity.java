package model;

import java.util.Arrays;

public class ArrayEntity {

    private int [] numberArray = new int [0];

    /**
     * Khoi tao mot doi tuong ArrayEntity rong.
     */
    public ArrayEntity() {
    }

    /**
     * Tra ve ban sao cua mang so nguyen dang luu tru.
     */
    public int [] getNumberArray() {
        // Tra ve ban sao mang de bao dam tinh dong goi.
        return Arrays.copyOf(this.numberArray, this.numberArray.length);
    }

    /**
     * Cap nhat mang so nguyen luu tru bang mot ban sao doc lap.
     */
    public void setNumberArray(int [] newNumberArray) {
        // Luu mang rong neu dau vao la null, nguoc lai sao chep cac phan tu.
        if (newNumberArray == null) {
            this.numberArray = new int [0];
        } else {
            this.numberArray = Arrays.copyOf(newNumberArray, newNumberArray.length);
        }
    }

    /**
     * Dinh dang mang so nguyen dang luu thanh chuoi co dau ngoac vuong.
     */
    @Override
    public String toString() {
        StringBuilder textBuilder = new StringBuilder();

        // Them dau ngoac vuong mo truoc cac phan tu mang.
        textBuilder.append("[");

        // Noi tung phan tu ngan cach bang dau phay va khoang trang.
        for (int index = 0; index < this.numberArray.length; index++) {
            textBuilder.append(this.numberArray[index]);

            // Chen dau ngan cach giua cac phan tu lien ke.
            if (index < (this.numberArray.length - 1)) {
                textBuilder.append(", ");
            }
        }

        // Them dau ngoac vuong dong.
        textBuilder.append("]");

        return textBuilder.toString();
    }
}
