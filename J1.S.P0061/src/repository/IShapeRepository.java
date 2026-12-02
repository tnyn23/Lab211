package repository;

import java.util.List;
import model.Shape;

public interface IShapeRepository {

    /**
     * Persists a shape object into the repository collection.
     */
    void saveShape(Shape newShape);

    /**
     * Returns all stored shapes in insertion order.
     */
    List<Shape> findAllShapeList();

    /**
     * Removes all shapes from the repository collection.
     */
    void clearShapeList();
}
