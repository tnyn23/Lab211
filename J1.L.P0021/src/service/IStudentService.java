package service;

import dto.StudentReportResponseDTO;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import dto.StudentUpdateRequestDTO;
import exception.StudentBusinessException;
import java.util.List;

public interface IStudentService {

    /**
     * Tao moi dang ky sinh vien sau khi kiem tra cac rang buoc nghiep vu.
     */
    StudentResponseDTO createStudent(
            StudentRequestDTO requestDTO) throws StudentBusinessException;

    /**
     * Loc ban ghi sinh vien theo tu khoa ten va sap xep tang dan theo ten.
     */
    List<StudentResponseDTO> findAndSortStudentList(StudentRequestDTO requestDTO);

    /**
     * Xu ly thao tac Cap nhat (U) hoac Xoa (D) tren ban ghi sinh vien.
     */
    StudentResponseDTO processUpdateOrDelete(
            StudentUpdateRequestDTO requestDTO) throws StudentBusinessException;

    /**
     * Tong hop tong so khoa hoc theo tung sinh vien va khoa hoc de bao cao.
     */
    List<StudentReportResponseDTO> generateReportList();
}
