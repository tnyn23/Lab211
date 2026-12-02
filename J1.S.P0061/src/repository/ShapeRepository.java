package repository;

import java.util.ArrayList;
import java.util.List;
import model.Shape;

public class ShapeRepository implements IShapeRepository {

    private final List<Shape> shapeList;

    /**
     * Constructs a ShapeRepository backed by an empty list.
     */
    public ShapeRepository() {
        // Initialize in-memory polymorphic shape collection.
        this.shapeList = new ArrayList<>();
    }

    /**
     * Appends a new shape into the repository list.
     */
    @Override
    public void saveShape(Shape newShape) {
        // Store shape instance only when reference is non-null.
        if (newShape != null) {
            this.shapeList.add(newShape);
        }
    }

    /**
     * Returns a defensive copy of all stored shapes.
     */
    @Override
    public List<Shape> findAllShapeList() {
        List<Shape> copiedShapeList = new ArrayList<>(this.shapeList);

        // Return copy to protect internal list encapsulation.
        return copiedShapeList;
    }

    /**
     * Clears every shape currently stored in the repository.
     */
    @Override
    public void clearShapeList() {
        // Remove all existing entries from internal shape list.
        this.shapeList.clear();
    }
}
