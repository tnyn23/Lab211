package controller;

import constants.Constants;
import constants.Message;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import java.util.List;
import service.StudentService;
import view.StudentView;

public class StudentController {

    private final StudentService service = new StudentService();
    private final StudentView view = new StudentView();

    // Khoi tao StudentController mac dinh
    public StudentController() {
    }

    // Tao sinh vien, hien thi ket qua 1 lan va tra ve co du moc hoi Y/N chua
    public boolean createStudent(StudentRequestDTO dto) throws Exception {
        boolean reachedLimit = this.service.createStudent(dto);

        this.view.setMessage(Message.CREATE_SUCCESS);
        this.view.display();
        return reachedLimit;
    }

    // Tim kiem va sap xep sinh vien theo ten, hien thi bang 1 lan
    public void findAndSort(StudentRequestDTO dto) throws Exception {
        List<StudentResponseDTO> resultList = this.service.findAndSort(dto);

        this.view.setHeader(Message.HEADER_FIND_SORT);
        this.view.setDataList(resultList);
        this.view.display();
    }

    // Cap nhat (them course moi) hoac xoa sinh vien theo Id
    public void updateOrDelete(StudentRequestDTO dto) throws Exception {
        this.service.updateOrDelete(dto);

        // Chon thong bao phu hop voi thao tac U hoac D
        if (Constants.ACTION_DELETE.equals(dto.getAction())) {
            this.view.setMessage(Message.DELETE_SUCCESS);
        } else {
            // Hien thi thong bao cap nhat thanh cong khi chon U
            this.view.setMessage(Message.UPDATE_SUCCESS);
        }

        this.view.display();
    }

    // Tong hop va hien thi bao cao so lan hoc tung mon 1 lan
    public void report() throws Exception {
        List<StudentResponseDTO> reportList = this.service.getReportList();

        this.view.setHeader(Message.HEADER_REPORT);
        this.view.setDataList(reportList);
        this.view.display();
    }
}
