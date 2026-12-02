package service;

import constants.Message;
import dto.DoctorRequestDTO;
import dto.DoctorResponseDTO;
import exception.DoctorException;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Doctor;
import repository.IDoctorRepository;

public class DoctorService implements IDoctorService {

    private final IDoctorRepository doctorRepository;

    /**
     * Constructs DoctorService with an injected repository dependency.
     */
    public DoctorService(IDoctorRepository newDoctorRepository) {
        // Store repository reference to decouple business logic from storage.
        this.doctorRepository = newDoctorRepository;
    }

    /**
     * Normalizes a doctor code into an uppercase lookup key.
     */
    private String normalizeCodeKey(String rawCode) {
        // Trim and convert code to uppercase for case-insensitive lookup.
        return rawCode.trim().toUpperCase();
    }

    /**
     * Validates repository, request DTO, and duplicate code before adding doctor.
     */
    @Override
    public boolean addDoctor(DoctorRequestDTO requestDto) throws DoctorException {
        String codeKey = "";
        StringBuilder errorBuilder = new StringBuilder();
        Doctor createdDoctor = null;

        // Ensure repository exists before processing.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Ensure request DTO and availability are provided.
        if ((requestDto == null) || (requestDto.getAvailability() == null)) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(requestDto.getCode());

        // Reject duplicate doctor code regardless of letter case.
        if (this.doctorRepository.existsByCode(codeKey)) {
            errorBuilder.append(Message.ERROR_CODE_DUPLICATE_PREFIX);
            errorBuilder.append(requestDto.getCode());
            errorBuilder.append(Message.ERROR_CODE_DUPLICATE_SUFFIX);
            throw new DoctorException(errorBuilder.toString());
        }

        // Create doctor entity and persist it through the repository.
        createdDoctor = new Doctor(
                requestDto.getCode().trim(),
                requestDto.getName(),
                requestDto.getSpecialization(),
                requestDto.getAvailability()
        );
        this.doctorRepository.saveDoctor(codeKey, createdDoctor);

        return true;
    }

    /**
     * Updates non-blank fields of an existing doctor while keeping blank ones.
     */
    @Override
    public boolean updateDoctor(DoctorRequestDTO requestDto) throws DoctorException {
        String codeKey = "";
        Doctor existingDoctor = null;

        // Validate repository exists before updating.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Validate request DTO is not null.
        if (requestDto == null) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(requestDto.getCode());
        existingDoctor = this.doctorRepository.findByCode(codeKey);

        // Ensure target doctor code exists in storage.
        if (existingDoctor == null) {
            throw new DoctorException(Message.ERROR_CODE_NOT_EXIST);
        }

        // Update name only when a non-blank replacement was provided.
        if ((requestDto.getName() != null) && !requestDto.getName().isEmpty()) {
            existingDoctor.setName(requestDto.getName());
        }

        // Update specialization only when a non-blank replacement was provided.
        if ((requestDto.getSpecialization() != null)
                && !requestDto.getSpecialization().isEmpty()) {
            existingDoctor.setSpecialization(requestDto.getSpecialization());
        }

        // Update availability only when user entered a new number.
        if (requestDto.getAvailability() != null) {
            existingDoctor.setAvailability(requestDto.getAvailability());
        }

        // Persist updated doctor entity back into the repository.
        this.doctorRepository.saveDoctor(codeKey, existingDoctor);

        return true;
    }

    /**
     * Removes a doctor by code from storage if present.
     */
    @Override
    public boolean deleteDoctor(String targetCode) throws DoctorException {
        String codeKey = "";
        boolean isDeleted = false;

        // Validate repository exists before deleting.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Validate target code is non-blank.
        if ((targetCode == null) || targetCode.trim().isEmpty()) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(targetCode);
        isDeleted = this.doctorRepository.deleteByCode(codeKey);

        // Throw exception if doctor code is not found.
        if (!isDeleted) {
            throw new DoctorException(Message.ERROR_CODE_NOT_EXIST);
        }

        return true;
    }

    /**
     * Filters doctors matching keyword and maps them to DoctorResponseDTO entries.
     */
    @Override
    public Map<String, DoctorResponseDTO> searchDoctor(String keyword)
            throws DoctorException {
        Map<String, Doctor> sourceDoctorMap = null;
        Map<String, DoctorResponseDTO> matchedDoctorMap = new LinkedHashMap<>();
        String normalizedKeyword = "";
        boolean isMatched = false;

        // Validate repository exists before searching.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Normalize keyword to lowercase for case-insensitive matching.
        if (keyword != null) {
            normalizedKeyword = keyword.trim().toLowerCase();
        }

        sourceDoctorMap = this.doctorRepository.findAllDoctorMap();

        // Check every doctor record against the normalized keyword.
        for (Map.Entry<String, Doctor> entry : sourceDoctorMap.entrySet()) {
            Doctor currentDoctor = entry.getValue();
            isMatched = this.matchesKeyword(currentDoctor, normalizedKeyword);

            // Convert matched doctor to ResponseDTO and preserve order.
            if (isMatched) {
                matchedDoctorMap.put(
                        entry.getKey(),
                        this.mapToResponseDto(currentDoctor)
                );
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

    /**
     * Converts a Doctor model entity into a DoctorResponseDTO for the view layer.
     */
    private DoctorResponseDTO mapToResponseDto(Doctor sourceDoctor) {
        // Copy display attributes from entity to response DTO.
        return new DoctorResponseDTO(
                sourceDoctor.getCode(),
                sourceDoctor.getName(),
                sourceDoctor.getSpecialization(),
                sourceDoctor.getAvailability()
        );
    }
}
