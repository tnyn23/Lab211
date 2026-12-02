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
     * Khoi tao StudentController voi repository, service va view mac dinh.
     */
    public StudentController() {
        // Gan phu thuoc mac dinh de Main tach biet khoi cac tang duoi.
        this(new StudentService(new StudentRepository()), new StudentView());
    }

    /**
     * Khoi tao StudentController voi service va view duoc truyen vao.
     */
    public StudentController(
            IStudentService newStudentService,
            StudentView newStudentView) {
        // Luu service va view duoc tiem phu thuoc.
        this.studentService = newStudentService;
        this.studentView = newStudentView;
    }

    /**
     * Xu ly tao moi dang ky sinh vien va hien thi ket qua mot lan.
     */
    public void handleCreateStudent(StudentRequestDTO requestDTO) {
        StudentResponseDTO createdDTO = null;
        String outputText = "";

        // Uy quyen tao moi cho service va dinh dang thong bao ket qua.
        try {
            createdDTO = this.studentService.createStudent(requestDTO);
            outputText = formatActionSummary(Message.SUCCESS_CREATE, createdDTO);
        } catch (StudentBusinessException ex) {
            outputText = ex.getMessage();
        }

        // Truyen ket qua qua thuoc tinh view va hien thi dung mot lan.
        this.studentView.setDisplayMessage(outputText);
        this.studentView.render();
    }

    /**
     * Xu ly tim kiem, sap xep sinh vien va hien thi bang mot lan.
     */
    public void handleFindAndSort(StudentRequestDTO requestDTO) {
        List<StudentResponseDTO> matchedResponseList =
                this.studentService.findAndSortStudentList(requestDTO);

        // Truyen danh sach DTO da sap xep cho view va hien thi mot lan.
        this.studentView.setStudentResponseList(matchedResponseList);
        this.studentView.render();
    }

    /**
     * Xu ly cap nhat hoac xoa ban ghi sinh vien va hien thi mot lan.
     */
    public void handleUpdateOrDelete(StudentUpdateRequestDTO requestDTO) {
        StudentResponseDTO affectedDTO = null;
        String prefixMessage = "";
        String outputText = "";

        // Uy quyen cap nhat/xoa cho service va dinh dang thong bao ket qua.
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

        // Truyen ket qua qua thuoc tinh view va hien thi dung mot lan.
        this.studentView.setDisplayMessage(outputText);
        this.studentView.render();
    }

    /**
     * Tong hop bao cao so luong khoa hoc cua sinh vien va hien thi mot lan.
     */
    public void handleReport() {
        List<StudentReportResponseDTO> reportResponseList =
                this.studentService.generateReportList();

        // Truyen danh sach bao cao cho view va hien thi dung mot lan.
        this.studentView.setReportResponseList(reportResponseList);
        this.studentView.render();
    }

    /**
     * Dinh dang dong tom tat cho ket qua tao moi, cap nhat hoac xoa.
     */
    private String formatActionSummary(
            String prefixMessage,
            StudentResponseDTO targetDTO) {
        StringBuilder summaryBuilder = new StringBuilder();

        // Ghep dong trang thai bang StringBuilder de tranh noi chuoi truc tiep.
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
