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
        // So khop voi mon Java
        if ("JAVA".equalsIgnoreCase(input)) {
            return CourseType.JAVA;
        }

        // So khop voi mon .Net
        if (".NET".equalsIgnoreCase(input)) {
            return CourseType.DOT_NET;
        }

        // Chap nhan ca hai cach go C/C++ hoac C++
        if ("C/C++".equalsIgnoreCase(input) || "C++".equalsIgnoreCase(input)) {
            return CourseType.C_CPP;
        }

        throw new Exception(Message.INVALID_COURSE);
    }
}
