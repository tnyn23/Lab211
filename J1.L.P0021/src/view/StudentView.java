package view;

import constants.Message;
import dto.StudentReportResponseDTO;
import dto.StudentResponseDTO;
import java.util.List;

public class StudentView {

    private String displayMessage = "";
    private List<StudentResponseDTO> studentResponseList = null;
    private List<StudentReportResponseDTO> reportResponseList = null;

    /**
     * Gan thong bao dang chuoi de hien thi va xoa cac du lieu bang.
     */
    public void setDisplayMessage(String newDisplayMessage) {
        // Gan thuoc tinh thong bao va xoa tham chieu cac danh sach truoc.
        this.displayMessage = newDisplayMessage;
        this.studentResponseList = null;
        this.reportResponseList = null;
    }

    /**
     * Gan danh sach DTO sinh vien de in bang va xoa cac du lieu khac.
     */
    public void setStudentResponseList(List<StudentResponseDTO> newStudentResponseList) {
        // Gan du lieu bang sinh vien va dat lai cac thuoc tinh hien thi khac.
        this.studentResponseList = newStudentResponseList;
        this.reportResponseList = null;
        this.displayMessage = "";
    }

    /**
     * Gan danh sach DTO bao cao de in bang va xoa cac du lieu khac.
     */
    public void setReportResponseList(List<StudentReportResponseDTO> newReportResponseList) {
        // Gan du lieu bang bao cao va dat lai cac thuoc tinh hien thi khac.
        this.reportResponseList = newReportResponseList;
        this.studentResponseList = null;
        this.displayMessage = "";
    }

    /**
     * Dinh dang du lieu dang kich hoat bang StringBuilder va in mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Chon kieu dinh dang tuy theo thuoc tinh phan hoi nao co du lieu.
        if (this.studentResponseList != null) {
            appendStudentTable(outputBuilder);
        } else if (this.reportResponseList != null) {
            appendReportTable(outputBuilder);
        } else {
            outputBuilder.append(this.displayMessage);
        }

        // In toan bo ket qua da ghep dung mot lan cho moi luong.
        System.out.println(outputBuilder.toString());
    }

    /**
     * Noi bang danh sach dang ky sinh vien da dinh dang vao StringBuilder.
     */
    private void appendStudentTable(StringBuilder outputBuilder) {
        // Xu ly truong hop ket qua tim kiem rong.
        if (this.studentResponseList.isEmpty()) {
            outputBuilder.append(Message.INFO_EMPTY_LIST);
            return;
        }

        outputBuilder.append(Message.TABLE_STUDENT_HEADER);
        outputBuilder.append("\n");
        outputBuilder.append(Message.TABLE_STUDENT_DIVIDER);

        // Noi tung dong da dinh dang cho moi StudentResponseDTO.
        for (StudentResponseDTO currentDTO : this.studentResponseList) {
            outputBuilder.append("\n");
            outputBuilder.append(String.format(
                    Message.TABLE_STUDENT_ROW_FORMAT,
                    currentDTO.getStudentId(),
                    currentDTO.getStudentName(),
                    currentDTO.getSemester(),
                    currentDTO.getCourseLabel()));
        }
    }

    /**
     * Noi bang bao cao tong so khoa hoc da dinh dang vao StringBuilder.
     */
    private void appendReportTable(StringBuilder outputBuilder) {
        // Xu ly truong hop danh sach bao cao rong.
        if (this.reportResponseList.isEmpty()) {
            outputBuilder.append(Message.INFO_EMPTY_REPORT);
            return;
        }

        outputBuilder.append(Message.TABLE_REPORT_HEADER);
        outputBuilder.append("\n");
        outputBuilder.append(Message.TABLE_REPORT_DIVIDER);

        // Noi tung dong da dinh dang cho moi muc bao cao da tong hop.
        for (StudentReportResponseDTO currentReport : this.reportResponseList) {
            outputBuilder.append("\n");
            outputBuilder.append(String.format(
                    Message.TABLE_REPORT_ROW_FORMAT,
                    currentReport.getStudentName(),
                    currentReport.getCourseLabel(),
                    currentReport.getTotalCourseCount()));
        }
    }
}
