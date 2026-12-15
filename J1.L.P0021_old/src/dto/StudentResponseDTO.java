package dto;

import constants.Constants;

public class StudentResponseDTO {

    private final String studentName;
    private final String secondColumn;
    private final String thirdColumn;

    // Khoi tao mot dong ket qua cho Find/Sort hoac Report
    public StudentResponseDTO(
            String newStudentName,
            String newSecondColumn,
            String newThirdColumn
    ) {
        this.studentName = newStudentName;
        this.secondColumn = newSecondColumn;
        this.thirdColumn = newThirdColumn;
    }

    // Dinh dang ban ghi thanh mot dong 3 cot ngan cach boi dau |
    @Override
    public String toString() {
        return String.format(
                Constants.ROW_FORMAT,
                this.studentName,
                this.secondColumn,
                this.thirdColumn
        );
    }
}
