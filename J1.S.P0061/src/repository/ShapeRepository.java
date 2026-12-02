package repository;

import java.util.ArrayList;
import java.util.List;
import model.Shape;

public class ShapeRepository implements IShapeRepository {

    private final List<Shape> shapeList;

    /**
     * Khoi tao ShapeRepository voi mot danh sach rong.
     */
    public ShapeRepository() {
        // Khoi tao danh sach da hinh luu cac hinh trong bo nho.
        this.shapeList = new ArrayList<>();
    }

    /**
     * Them mot hinh moi vao danh sach cua repository.
     */
    @Override
    public void saveShape(Shape newShape) {
        // Chi luu doi tuong hinh khi tham chieu khac null.
        if (newShape != null) {
            this.shapeList.add(newShape);
        }
    }

    /**
     * Tra ve ban sao doc lap cua tat ca cac hinh da luu.
     */
    @Override
    public List<Shape> findAllShapeList() {
        List<Shape> copiedShapeList = new ArrayList<>(this.shapeList);

        // Tra ve ban sao de bao ve tinh dong goi cua danh sach noi bo.
        return copiedShapeList;
    }

    /**
     * Xoa toan bo cac hinh dang duoc luu trong repository.
     */
    @Override
    public void clearShapeList() {
        // Xoa tat ca phan tu hien co khoi danh sach noi bo.
        this.shapeList.clear();
    }
}
