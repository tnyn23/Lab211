package controller;

import constants.Constants;
import constants.Message;
import dto.StudentReportResponseDTO;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import dto.StudentUpdateRequestDTO;
import exception.StudentBusinessException;
import java.util.List;
import repository.StudentRepository;
import service.IStudentService;
import service.StudentService;
import view.StudentView;

public class StudentController {

    private final IStudentService studentService;
    private final StudentView studentView;

    /**
     * Constructs StudentController with default repository, service, and view.
     */
    public StudentController() {
        // Wire default dependencies so Main stays decoupled from lower layers.
        this(new StudentService(new StudentRepository()), new StudentView());
    }

    /**
     * Constructs StudentController with injected service and view dependencies.
     */
    public StudentController(
            IStudentService newStudentService,
            StudentView newStudentView) {
        // Store injected service and view instances for dependency injection.
        this.studentService = newStudentService;
        this.studentView = newStudentView;
    }

    /**
     * Handles creating a student enrollment and renders the result once.
     */
    public void handleCreateStudent(StudentRequestDTO requestDTO) {
        StudentResponseDTO createdDTO = null;
        String outputText = "";

        // Delegate creation to service and format outcome message.
        try {
            createdDTO = this.studentService.createStudent(requestDTO);
            outputText = formatActionSummary(Message.SUCCESS_CREATE, createdDTO);
        } catch (StudentBusinessException ex) {
            outputText = ex.getMessage();
        }

        // Send result to view attribute and render exactly once.
        this.studentView.setDisplayMessage(outputText);
        this.studentView.render();
    }

    /**
     * Handles finding and sorting students and renders the table once.
     */
    public void handleFindAndSort(StudentRequestDTO requestDTO) {
        List<StudentResponseDTO> matchedResponseList =
                this.studentService.findAndSortStudentList(requestDTO);

        // Pass sorted DTO list to view attribute and render exactly once.
        this.studentView.setStudentResponseList(matchedResponseList);
        this.studentView.render();
    }

    /**
     * Handles updating or deleting a student enrollment and renders once.
     */
    public void handleUpdateOrDelete(StudentUpdateRequestDTO requestDTO) {
        StudentResponseDTO affectedDTO = null;
        String prefixMessage = "";
        String outputText = "";

        // Delegate update/delete action to service and format outcome message.
        try {
            affectedDTO = this.studentService.processUpdateOrDelete(requestDTO);
            if (Constants.ACTION_DELETE.equalsIgnoreCase(requestDTO.getActionType())) {
                prefixMessage = Message.SUCCESS_DELETE;
            } else {
                prefixMessage = Message.SUCCESS_UPDATE;
            }
            outputText = formatActionSummary(prefixMessage, affectedDTO);
        } catch (StudentBusinessException ex) {
            outputText = ex.getMessage();
        }

        // Send result to view attribute and render exactly once.
        this.studentView.setDisplayMessage(outputText);
        this.studentView.render();
    }

    /**
     * Generates the student course total report and renders the table once.
     */
    public void handleReport() {
        List<StudentReportResponseDTO> reportResponseList =
                this.studentService.generateReportList();

        // Pass aggregated report list to view attribute and render exactly once.
        this.studentView.setReportResponseList(reportResponseList);
        this.studentView.render();
    }

    /**
     * Formats a concise one-line summary for create, update, or delete outcomes.
     */
    private String formatActionSummary(
            String prefixMessage,
            StudentResponseDTO targetDTO) {
        StringBuilder summaryBuilder = new StringBuilder();

        // Assemble status line with StringBuilder to avoid String concatenation.
        summaryBuilder.append(prefixMessage);
        summaryBuilder.append(targetDTO.getStudentId());
        summaryBuilder.append(Constants.SUMMARY_SEPARATOR);
        summaryBuilder.append(targetDTO.getStudentName());
        summaryBuilder.append(Constants.SUMMARY_SEPARATOR);
        summaryBuilder.append(targetDTO.getSemester());
        summaryBuilder.append(Constants.SUMMARY_SEPARATOR);
        summaryBuilder.append(targetDTO.getCourseLabel());

        return summaryBuilder.toString();
    }
}
