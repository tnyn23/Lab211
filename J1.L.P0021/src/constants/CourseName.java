package constants;

public enum CourseName {

    JAVA(1, "Java"),
    DOT_NET(2, ".Net"),
    C_CPP(3, "C/C++");

    private final int courseChoice;
    private final String courseLabel;

    /**
     * Khoi tao hang so enum CourseName voi ma lua chon va nhan hien thi.
     */
    CourseName(int newCourseChoice, String newCourseLabel) {
        // Khoi tao ma so lua chon va ten khoa hoc de hien thi.
        this.courseChoice = newCourseChoice;
        this.courseLabel = newCourseLabel;
    }

    /**
     * Tra ve ma so lua chon cua khoa hoc.
     */
    public int getCourseChoice() {
        return this.courseChoice;
    }

    /**
     * Tra ve ten hien thi cua khoa hoc.
     */
    public String getCourseLabel() {
        return this.courseLabel;
    }

    /**
     * Tim CourseName theo ma lua chon menu, tra ve null neu khong thay.
     */
    public static CourseName fromChoice(int targetChoice) {
        CourseName matchedCourse = null;

        // Duyet cac gia tri enum de tim ma lua chon trung khop.
        for (CourseName currentCourse : CourseName.values()) {
            if (currentCourse.getCourseChoice() == targetChoice) {
                matchedCourse = currentCourse;
                break;
            }
        }

        return matchedCourse;
    }

    /**
     * Tim CourseName theo ten khong phan biet hoa thuong, tra ve null neu khong khop.
     */
    public static CourseName fromLabel(String targetLabel) {
        CourseName matchedCourse = null;
        String trimmedLabel = "";

        // Tra ve null ngay neu nhan dau vao rong hoac null.
        if ((targetLabel == null) || targetLabel.trim().isEmpty()) {
            return null;
        }

        trimmedLabel = targetLabel.trim();

        // Duyet cac gia tri enum de tim ten khop khong phan biet hoa thuong.
        for (CourseName currentCourse : CourseName.values()) {
            if (currentCourse.getCourseLabel().equalsIgnoreCase(trimmedLabel)) {
                matchedCourse = currentCourse;
                break;
            }
        }

        return matchedCourse;
    }
}
