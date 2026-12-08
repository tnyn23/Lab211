package repository;

public interface IArrayRepository {

    // Luu mang so nguyen vao kho du lieu
    void save(int [] newNumberArray);

    // Lay mang so nguyen tu kho du lieu
    int [] findArray();
}
