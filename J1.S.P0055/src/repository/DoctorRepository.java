package repository;

import java.util.LinkedHashMap;
import java.util.Map;
import model.Doctor;

public class DoctorRepository implements IDoctorRepository {

    private final Map<String, Doctor> doctorMap = new LinkedHashMap<>();

    /**
     * Checks whether the given normalized code key exists in doctorMap.
     */
    @Override
    public boolean existsByCode(String codeKey) {
        boolean isFound = false;

        // Check map membership only when key is non-null.
        if (codeKey != null) {
            isFound = this.doctorMap.containsKey(codeKey);
        }

        return isFound;
    }

    /**
     * Retrieves the doctor stored under the given normalized code key.
     */
    @Override
    public Doctor findByCode(String codeKey) {
        Doctor matchedDoctor = null;

        // Look up doctor entry when key is non-null.
        if (codeKey != null) {
            matchedDoctor = this.doctorMap.get(codeKey);
        }

        return matchedDoctor;
    }

    /**
     * Inserts or updates a doctor record inside doctorMap.
     */
    @Override
    public void saveDoctor(String codeKey, Doctor newDoctor) {
        // Store doctor entity under its normalized uppercase key.
        this.doctorMap.put(codeKey, newDoctor);
    }

    /**
     * Deletes the doctor associated with codeKey if present.
     */
    @Override
    public boolean deleteByCode(String codeKey) {
        boolean isDeleted = false;

        // Remove entry only if the normalized code key exists.
        if ((codeKey != null) && this.doctorMap.containsKey(codeKey)) {
            this.doctorMap.remove(codeKey);
            isDeleted = true;
        }

        return isDeleted;
    }

    /**
     * Returns a defensive LinkedHashMap copy of all stored doctors.
     */
    @Override
    public Map<String, Doctor> findAllDoctorMap() {
        // Return a copy to protect internal map encapsulation.
        return new LinkedHashMap<>(this.doctorMap);
    }
}
