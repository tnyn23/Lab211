package constants;

public enum TaskType {

    CODE(1, "Code"),
    TEST(2, "Test"),
    DESIGN(3, "Design"),
    REVIEW(4, "Review");

    private final int typeId;
    private final String typeName;

    /**
     * Khoi tao mot phan tu TaskType voi Id va ten hien thi.
     */
    TaskType(int newTypeId, String newTypeName) {
        // Luu ma so va ten hien thi cua loai cong viec.
        this.typeId = newTypeId;
        this.typeName = newTypeName;
    }

    /**
     * Tra ve ma so Id cua loai cong viec.
     */
    public int getTypeId() {
        return this.typeId;
    }

    /**
     * Tra ve ten hien thi cua loai cong viec.
     */
    public String getTypeName() {
        return this.typeName;
    }

    /**
     * Tim TaskType tuong ung voi ma so Id.
     */
    public static TaskType fromTypeId(int targetTypeId) {
        TaskType matchedType = null;

        // Duyet tat ca gia tri enum de tim ma Id trung khop.
        for (TaskType currentType : TaskType.values()) {

            // Dung tim kiem khi ma Id cua enum khop targetTypeId.
            if (currentType.getTypeId() == targetTypeId) {
                matchedType = currentType;
                break;
            }
        }

        return matchedType;
    }
}
