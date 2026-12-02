package repository;

import java.util.List;
import model.Shape;

public interface IShapeRepository {

    /**
     * Luu mot doi tuong hinh vao danh sach cua repository.
     */
    void saveShape(Shape newShape);

    /**
     * Tra ve tat ca cac hinh da luu theo thu tu them vao.
     */
    List<Shape> findAllShapeList();

    /**
     * Xoa toan bo cac hinh trong danh sach cua repository.
     */
    void clearShapeList();
}
