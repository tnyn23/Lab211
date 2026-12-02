package constants;

public enum TaskType {

    CODE(1, "Code"),
    TEST(2, "Test"),
    DESIGN(3, "Design"),
    REVIEW(4, "Review");

    private final int typeId;
    private final String typeName;

    /**
     * Constructs a TaskType enum item with Id and display name.
     */
    TaskType(int newTypeId, String newTypeName) {
        // Store enum numeric code and readable label.
        this.typeId = newTypeId;
        this.typeName = newTypeName;
    }

    /**
     * Returns the numeric Id of the task type.
     */
    public int getTypeId() {
        return this.typeId;
    }

    /**
     * Returns the display name of the task type.
     */
    public String getTypeName() {
        return this.typeName;
    }

    /**
     * Resolves a TaskType from its numeric Id.
     */
    public static TaskType fromTypeId(int targetTypeId) {
        TaskType matchedType = null;

        // Search all enum values for a matching numeric Id.
        for (TaskType currentType : TaskType.values()) {

            // Stop when enum type Id matches targetTypeId.
            if (currentType.getTypeId() == targetTypeId) {
                matchedType = currentType;
                break;
            }
        }

        return matchedType;
    }
}
