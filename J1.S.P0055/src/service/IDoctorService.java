package service;

import dto.DoctorRequestDTO;
import dto.DoctorResponseDTO;
import exception.DoctorException;
import java.util.Map;

public interface IDoctorService {

    /**
     * Validates and adds a new doctor through the repository.
     */
    boolean addDoctor(DoctorRequestDTO requestDto) throws DoctorException;

    /**
     * Validates and updates an existing doctor through the repository.
     */
    boolean updateDoctor(DoctorRequestDTO requestDto) throws DoctorException;

    /**
     * Validates and deletes an existing doctor by code.
     */
    boolean deleteDoctor(String targetCode) throws DoctorException;

    /**
     * Searches doctors whose fields contain the keyword (case-insensitive).
     */
    Map<String, DoctorResponseDTO> searchDoctor(String keyword) throws DoctorException;
}
