package controller;

import constants.Message;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import java.util.List;
import service.StudentService;
import view.StudentView;

public class StudentController {

    private final StudentService studentService = new StudentService();
    private final StudentView studentView = new StudentView();

    // Khoi tao StudentController mac dinh
    public StudentController() {
    }

    // Tao sinh vien va tra ve co du moc so luong de hoi Y/N hay chua
    public boolean createStudent(StudentRequestDTO studentRequest)
            throws Exception {
        return this.studentService.createStudent(studentRequest);
    }

    // Tim kiem va sap xep sinh vien theo ten, hien thi bang 1 lan
    public void findAndSort(StudentRequestDTO studentRequest) throws Exception {
        List<StudentResponseDTO> resultList =
                this.studentService.findAndSort(studentRequest);

        this.studentView.setHeader(Message.HEADER_FIND_SORT);
        this.studentView.setDataList(resultList);
        this.studentView.display();
    }

    // Cap nhat ten va them mon hoc moi cho sinh vien theo Id
    public void updateStudent(StudentRequestDTO studentRequest)
            throws Exception {
        this.studentService.updateStudent(studentRequest);
    }

    // Xoa sinh vien theo ma Id
    public void deleteStudent(StudentRequestDTO studentRequest)
            throws Exception {
        this.studentService.deleteStudent(studentRequest);
    }

    // Tong hop va hien thi bao cao so lan hoc tung mon 1 lan
    public void report() throws Exception {
        List<StudentResponseDTO> reportList = this.studentService.getReportList();

        this.studentView.setHeader(Message.HEADER_REPORT);
        this.studentView.setDataList(reportList);
        this.studentView.display();
    }
}
