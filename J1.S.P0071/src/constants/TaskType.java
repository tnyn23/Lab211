package constants;

public enum TaskType {

    CODE(1, "Code"),
    TEST(2, "Test"),
    DESIGN(3, "Design"),
    REVIEW(4, "Review");

    private final int typeId;
    private final String typeName;

    // Khoi tao hang so loai cong viec voi ma so va ten
    private TaskType(int newTypeId, String newTypeName) {
        this.typeId = newTypeId;
        this.typeName = newTypeName;
    }

    // Lay ma so cua loai cong viec
    public int getTypeId() {
        return this.typeId;
    }

    // Lay ten hien thi cua loai cong viec
    public String getTypeName() {
        return this.typeName;
    }

    // Tra cuu TaskType tuong ung voi ma so nhap vao
    public static TaskType fromId(int targetId) {
        // Duyet danh sach enum de tim phan tu khop typeId
        for (TaskType item : TaskType.values()) {

            // Tra ve phan tu ngay khi khop ma so
            if (item.getTypeId() == targetId) {
                return item;
            }
        }

        return TaskType.CODE;
    }
}
