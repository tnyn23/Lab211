package service;

import constants.Message;
import dto.DoctorDto;
import exception.DoctorException;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Doctor;

public class DoctorService implements IDoctorService {

    /**
     * Normalizes a doctor code into an uppercase lookup key.
     */
    private String normalizeCodeKey(String rawCode) {
        // Trim and convert code to uppercase for case-insensitive lookup.
        return rawCode.trim().toUpperCase();
    }

    /**
     * Checks whether a doctor with the given code exists in doctorMap.
     */
    @Override
    public boolean existsByCode(Map<String, Doctor> doctorMap, String targetCode) {
        boolean isFound = false;
        String codeKey = "";

        // Return false immediately if map or code is invalid.
        if ((doctorMap != null) && (targetCode != null) && !targetCode.trim().isEmpty()) {
            codeKey = this.normalizeCodeKey(targetCode);
            isFound = doctorMap.containsKey(codeKey);
        }

        return isFound;
    }

    /**
     * Validates database, input DTO, and duplicate code before adding doctor.
     */
    @Override
    public boolean addDoctor(Map<String, Doctor> doctorMap, DoctorDto inputDto)
            throws DoctorException {
        String codeKey = "";
        StringBuilder errorBuilder = new StringBuilder();
        Doctor createdDoctor = null;

        // Ensure storage map and input DTO exist before processing.
        if (doctorMap == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        if ((inputDto == null) || (inputDto.getAvailability() == null)) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(inputDto.getCode());

        // Reject duplicate doctor code regardless of letter case.
        if (doctorMap.containsKey(codeKey)) {
            errorBuilder.append(Message.ERROR_CODE_DUPLICATE_PREFIX);
            errorBuilder.append(inputDto.getCode());
            errorBuilder.append(Message.ERROR_CODE_DUPLICATE_SUFFIX);
            throw new DoctorException(errorBuilder.toString());
        }

        // Create doctor entity and store it in the map.
        createdDoctor = new Doctor(
                inputDto.getCode().trim(),
                inputDto.getName(),
                inputDto.getSpecialization(),
                inputDto.getAvailability()
        );
        doctorMap.put(codeKey, createdDoctor);

        return true;
    }

    /**
     * Updates non-blank fields of an existing doctor while keeping blank ones.
     */
    @Override
    public boolean updateDoctor(Map<String, Doctor> doctorMap, DoctorDto inputDto)
            throws DoctorException {
        String codeKey = "";
        Doctor existingDoctor = null;

        // Validate database and input DTO before updating.
        if (doctorMap == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        if (inputDto == null) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(inputDto.getCode());

        // Ensure target doctor code exists in database.
        if (!doctorMap.containsKey(codeKey)) {
            throw new DoctorException(Message.ERROR_CODE_NOT_EXIST);
        }

        existingDoctor = doctorMap.get(codeKey);

        // Update only fields that were provided by the user.
        if ((inputDto.getName() != null) && !inputDto.getName().isEmpty()) {
            existingDoctor.setName(inputDto.getName());
        }

        if ((inputDto.getSpecialization() != null)
                && !inputDto.getSpecialization().isEmpty()) {
            existingDoctor.setSpecialization(inputDto.getSpecialization());
        }

        if (inputDto.getAvailability() != null) {
            existingDoctor.setAvailability(inputDto.getAvailability());
        }

        return true;
    }

    /**
     * Removes a doctor by code from doctorMap if present.
     */
    @Override
    public boolean deleteDoctor(Map<String, Doctor> doctorMap, String targetCode)
            throws DoctorException {
        String codeKey = "";

        // Validate database and target code before deleting.
        if (doctorMap == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        if ((targetCode == null) || targetCode.trim().isEmpty()) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(targetCode);

        // Throw exception if doctor code is not found.
        if (!doctorMap.containsKey(codeKey)) {
            throw new DoctorException(Message.ERROR_CODE_NOT_EXIST);
        }

        doctorMap.remove(codeKey);
        return true;
    }

    /**
     * Filters doctors matching keyword across code, name, specialization, or availability.
     */
    @Override
    public Map<String, Doctor> searchDoctor(Map<String, Doctor> doctorMap, String keyword)
            throws DoctorException {
        Map<String, Doctor> matchedDoctorMap = new LinkedHashMap<>();
        String normalizedKeyword = "";
        boolean isMatched = false;

        // Validate database exists before searching.
        if (doctorMap == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        if (keyword != null) {
            normalizedKeyword = keyword.trim().toLowerCase();
        }

        // Check every doctor record against the normalized keyword.
        for (Map.Entry<String, Doctor> entry : doctorMap.entrySet()) {
            Doctor currentDoctor = entry.getValue();
            isMatched = this.matchesKeyword(currentDoctor, normalizedKeyword);

            if (isMatched) {
                matchedDoctorMap.put(entry.getKey(), currentDoctor);
            }
        }

        return matchedDoctorMap;
    }

    /**
     * Determines whether any field of the doctor contains the keyword.
     */
    private boolean matchesKeyword(Doctor targetDoctor, String normalizedKeyword) {
        boolean isCodeMatch = false;
        boolean isNameMatch = false;
        boolean isSpecMatch = false;
        boolean isAvailMatch = false;

        // Return true for all doctors when keyword is empty.
        if (normalizedKeyword.isEmpty()) {
            return true;
        }

        // Perform case-insensitive substring matching on each field.
        isCodeMatch = targetDoctor.getCode().toLowerCase().contains(normalizedKeyword);
        isNameMatch = targetDoctor.getName().toLowerCase().contains(normalizedKeyword);
        isSpecMatch = targetDoctor.getSpecialization().toLowerCase()
                .contains(normalizedKeyword);
        isAvailMatch = String.valueOf(targetDoctor.getAvailability())
                .contains(normalizedKeyword);

        return (isCodeMatch || isNameMatch || isSpecMatch || isAvailMatch);
    }
}
