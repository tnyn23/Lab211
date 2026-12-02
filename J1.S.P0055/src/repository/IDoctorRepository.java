package repository;

import java.util.Map;
import model.Doctor;

public interface IDoctorRepository {

    /**
     * Checks whether a normalized doctor code key exists in storage.
     */
    boolean existsByCode(String codeKey);

    /**
     * Finds a stored doctor by its normalized code key, or returns null.
     */
    Doctor findByCode(String codeKey);

    /**
     * Saves or replaces a doctor entry under the normalized code key.
     */
    void saveDoctor(String codeKey, Doctor newDoctor);

    /**
     * Removes a doctor entry by normalized code key and returns result.
     */
    boolean deleteByCode(String codeKey);

    /**
     * Returns a defensive copy of all stored doctors preserving insertion order.
     */
    Map<String, Doctor> findAllDoctorMap();
}
