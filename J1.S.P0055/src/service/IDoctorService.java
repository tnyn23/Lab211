package service;

import dto.DoctorRequestDTO;
import dto.DoctorResponseDTO;
import exception.DoctorException;
import java.util.Map;

public interface IDoctorService {

    /**
     * Kiem tra hop le va them bac si moi thong qua repository.
     */
    boolean addDoctor(DoctorRequestDTO requestDto) throws DoctorException;

    /**
     * Kiem tra hop le va cap nhat bac si hien co thong qua repository.
     */
    boolean updateDoctor(DoctorRequestDTO requestDto) throws DoctorException;

    /**
     * Kiem tra hop le va xoa bac si hien co theo ma.
     */
    boolean deleteDoctor(String targetCode) throws DoctorException;

    /**
     * Tim kiem bac si co truong chua tu khoa (khong phan biet hoa thuong).
     */
    Map<String, DoctorResponseDTO> searchDoctor(String keyword) throws DoctorException;
}
