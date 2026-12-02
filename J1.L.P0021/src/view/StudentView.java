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
     * Sets a plain text message to display and clears any tabular payloads.
     */
    public void setDisplayMessage(String newDisplayMessage) {
        // Assign message attribute and clear previous list references.
        this.displayMessage = newDisplayMessage;
        this.studentResponseList = null;
        this.reportResponseList = null;
    }

    /**
     * Sets a student DTO list to render as a table and clears other payloads.
     */
    public void setStudentResponseList(List<StudentResponseDTO> newStudentResponseList) {
        // Assign student table payload and reset other render attributes.
        this.studentResponseList = newStudentResponseList;
        this.reportResponseList = null;
        this.displayMessage = "";
    }

    /**
     * Sets a report DTO list to render as a table and clears other payloads.
     */
    public void setReportResponseList(List<StudentReportResponseDTO> newReportResponseList) {
        // Assign report table payload and reset other render attributes.
        this.reportResponseList = newReportResponseList;
        this.studentResponseList = null;
        this.displayMessage = "";
    }

    /**
     * Formats the active payload with StringBuilder and prints once to console.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Dispatch formatting according to which response attribute is populated.
        if (this.studentResponseList != null) {
            appendStudentTable(outputBuilder);
        } else if (this.reportResponseList != null) {
            appendReportTable(outputBuilder);
        } else {
            outputBuilder.append(this.displayMessage);
        }

        // Print assembled output exactly once per workflow.
        System.out.println(outputBuilder.toString());
    }

    /**
     * Appends a formatted student enrollment table to the given StringBuilder.
     */
    private void appendStudentTable(StringBuilder outputBuilder) {
        // Handle empty search results gracefully.
        if (this.studentResponseList.isEmpty()) {
            outputBuilder.append(Message.INFO_EMPTY_LIST);
            return;
        }

        outputBuilder.append(Message.TABLE_STUDENT_HEADER);
        outputBuilder.append("\n");
        outputBuilder.append(Message.TABLE_STUDENT_DIVIDER);

        // Append one formatted row per student response DTO.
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
     * Appends a formatted course total report table to the given StringBuilder.
     */
    private void appendReportTable(StringBuilder outputBuilder) {
        // Handle empty report state gracefully.
        if (this.reportResponseList.isEmpty()) {
            outputBuilder.append(Message.INFO_EMPTY_REPORT);
            return;
        }

        outputBuilder.append(Message.TABLE_REPORT_HEADER);
        outputBuilder.append("\n");
        outputBuilder.append(Message.TABLE_REPORT_DIVIDER);

        // Append one formatted row per aggregated report entry.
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
