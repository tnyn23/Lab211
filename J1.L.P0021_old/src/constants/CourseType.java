package constants;

public enum CourseType {

    JAVA("Java"),
    DOT_NET(".Net"),
    C_CPP("C/C++");

    private final String displayName;

    // Khoi tao hang so mon hoc voi ten hien thi chuan
    private CourseType(String newDisplayName) {
        this.displayName = newDisplayName;
    }

    // Lay ten hien thi cua mon hoc
    public String getDisplayName() {
        return this.displayName;
    }

    // Chuyen chuoi nguoi dung nhap thanh CourseType khong phan biet hoa thuong
    public static CourseType fromInput(String input) throws Exception {
        // Duyet qua danh sach mon hoc de so khop theo ten hien thi
        for (CourseType item : CourseType.values()) {

            // Tra ve hang so mon hoc khi khop ten khong phan biet hoa thuong
            if (item.displayName.equalsIgnoreCase(input)) {
                return item;
            }
        }

        // Chap nhan them cach go tat C++ cho mon C/C++
        if (Constants.COURSE_CPP_ALIAS.equalsIgnoreCase(input)) {
            return CourseType.C_CPP;
        }

        throw new Exception(Message.INVALID_COURSE);
    }
}
