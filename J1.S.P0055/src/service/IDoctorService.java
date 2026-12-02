package service;

import dto.DoctorDto;
import exception.DoctorException;
import java.util.Map;
import model.Doctor;

public interface IDoctorService {

    /**
     * Checks whether a doctor code already exists in the map.
     */
    boolean existsByCode(Map<String, Doctor> doctorMap, String targetCode);

    /**
     * Validates and adds a new doctor into the map.
     */
    boolean addDoctor(Map<String, Doctor> doctorMap, DoctorDto inputDto)
            throws DoctorException;

    /**
     * Validates and updates an existing doctor in the map.
     */
    boolean updateDoctor(Map<String, Doctor> doctorMap, DoctorDto inputDto)
            throws DoctorException;

    /**
     * Validates and deletes an existing doctor by code from the map.
     */
    boolean deleteDoctor(Map<String, Doctor> doctorMap, String targetCode)
            throws DoctorException;

    /**
     * Searches doctors whose fields contain the keyword (case-insensitive).
     */
    Map<String, Doctor> searchDoctor(Map<String, Doctor> doctorMap, String keyword)
            throws DoctorException;
}
