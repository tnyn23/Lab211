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
     * Khoi tao DoctorService voi repository duoc truyen vao.
     */
    public DoctorService(IDoctorRepository newDoctorRepository) {
        // Luu tham chieu repository de tach logic nghiep vu khoi tang luu tru.
        this.doctorRepository = newDoctorRepository;
    }

    /**
     * Chuan hoa ma bac si thanh khoa in hoa de tra cuu.
     */
    private String normalizeCodeKey(String rawCode) {
        // Cat khoang trang va doi sang chu in hoa de tra cuu khong phan biet hoa thuong.
        return rawCode.trim().toUpperCase();
    }

    /**
     * Kiem tra repository, request DTO va ma trung lap truoc khi them bac si.
     */
    @Override
    public boolean addDoctor(DoctorRequestDTO requestDto) throws DoctorException {
        String codeKey = "";
        StringBuilder errorBuilder = new StringBuilder();
        Doctor createdDoctor = null;

        // Kiem tra repository ton tai truoc khi xu ly.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Kiem tra request DTO va so ca truc khac null.
        if ((requestDto == null) || (requestDto.getAvailability() == null)) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(requestDto.getCode());

        // Tu choi ma bac si bi trung khong phan biet hoa thuong.
        if (this.doctorRepository.existsByCode(codeKey)) {
            errorBuilder.append(Message.ERROR_CODE_DUPLICATE_PREFIX);
            errorBuilder.append(requestDto.getCode());
            errorBuilder.append(Message.ERROR_CODE_DUPLICATE_SUFFIX);
            throw new DoctorException(errorBuilder.toString());
        }

        // Tao thuc the bac si va luu thong qua repository.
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
     * Cap nhat cac truong khac rong cua bac si hien co, giu nguyen truong bo trong.
     */
    @Override
    public boolean updateDoctor(DoctorRequestDTO requestDto) throws DoctorException {
        String codeKey = "";
        Doctor existingDoctor = null;

        // Kiem tra repository ton tai truoc khi cap nhat.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Kiem tra request DTO khac null.
        if (requestDto == null) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(requestDto.getCode());
        existingDoctor = this.doctorRepository.findByCode(codeKey);

        // Dam bao ma bac si can cap nhat ton tai trong kho luu tru.
        if (existingDoctor == null) {
            throw new DoctorException(Message.ERROR_CODE_NOT_EXIST);
        }

        // Chi cap nhat ten khi nguoi dung nhap gia tri thay the khac rong.
        if ((requestDto.getName() != null) && !requestDto.getName().isEmpty()) {
            existingDoctor.setName(requestDto.getName());
        }

        // Chi cap nhat chuyen khoa khi nguoi dung nhap gia tri thay the khac rong.
        if ((requestDto.getSpecialization() != null)
                && !requestDto.getSpecialization().isEmpty()) {
            existingDoctor.setSpecialization(requestDto.getSpecialization());
        }

        // Chi cap nhat so ca truc khi nguoi dung nhap so moi.
        if (requestDto.getAvailability() != null) {
            existingDoctor.setAvailability(requestDto.getAvailability());
        }

        // Luu lai thuc the bac si da cap nhat vao repository.
        this.doctorRepository.saveDoctor(codeKey, existingDoctor);

        return true;
    }

    /**
     * Xoa bac si theo ma khoi kho luu tru neu ton tai.
     */
    @Override
    public boolean deleteDoctor(String targetCode) throws DoctorException {
        String codeKey = "";
        boolean isDeleted = false;

        // Kiem tra repository ton tai truoc khi xoa.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Kiem tra ma bac si can xoa khong duoc rong.
        if ((targetCode == null) || targetCode.trim().isEmpty()) {
            throw new DoctorException(Message.ERROR_DATA_NOT_EXIST);
        }

        codeKey = this.normalizeCodeKey(targetCode);
        isDeleted = this.doctorRepository.deleteByCode(codeKey);

        // Nem ngoai le neu khong tim thay ma bac si.
        if (!isDeleted) {
            throw new DoctorException(Message.ERROR_CODE_NOT_EXIST);
        }

        return true;
    }

    /**
     * Loc bac si khop tu khoa va chuyen thanh map DoctorResponseDTO.
     */
    @Override
    public Map<String, DoctorResponseDTO> searchDoctor(String keyword)
            throws DoctorException {
        Map<String, Doctor> sourceDoctorMap = null;
        Map<String, DoctorResponseDTO> matchedDoctorMap = new LinkedHashMap<>();
        String normalizedKeyword = "";
        boolean isMatched = false;

        // Kiem tra repository ton tai truoc khi tim kiem.
        if (this.doctorRepository == null) {
            throw new DoctorException(Message.ERROR_DB_NOT_EXIST);
        }

        // Chuan hoa tu khoa sang chu thuong de tim kiem khong phan biet hoa thuong.
        if (keyword != null) {
            normalizedKeyword = keyword.trim().toLowerCase();
        }

        sourceDoctorMap = this.doctorRepository.findAllDoctorMap();

        // Kiem tra tung ban ghi bac si voi tu khoa da chuan hoa.
        for (Map.Entry<String, Doctor> entry : sourceDoctorMap.entrySet()) {
            Doctor currentDoctor = entry.getValue();
            isMatched = this.matchesKeyword(currentDoctor, normalizedKeyword);

            // Chuyen bac si khop sang ResponseDTO va giu nguyen thu tu.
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
     * Kiem tra xem bat ky truong nao cua bac si co chua tu khoa hay khong.
     */
    private boolean matchesKeyword(Doctor targetDoctor, String normalizedKeyword) {
        boolean isCodeMatch = false;
        boolean isNameMatch = false;
        boolean isSpecMatch = false;
        boolean isAvailMatch = false;

        // Tra ve true cho moi bac si khi tu khoa rong.
        if (normalizedKeyword.isEmpty()) {
            return true;
        }

        // Kiem tra chuoi con khong phan biet hoa thuong tren tung truong.
        isCodeMatch = targetDoctor.getCode().toLowerCase().contains(normalizedKeyword);
        isNameMatch = targetDoctor.getName().toLowerCase().contains(normalizedKeyword);
        isSpecMatch = targetDoctor.getSpecialization().toLowerCase()
                .contains(normalizedKeyword);
        isAvailMatch = String.valueOf(targetDoctor.getAvailability())
                .contains(normalizedKeyword);

        return (isCodeMatch || isNameMatch || isSpecMatch || isAvailMatch);
    }

    /**
     * Chuyen doi thuc the Doctor sang DoctorResponseDTO cho tang view.
     */
    private DoctorResponseDTO mapToResponseDto(Doctor sourceDoctor) {
        // Sao chep cac thuoc tinh hien thi tu model sang response DTO.
        return new DoctorResponseDTO(
                sourceDoctor.getCode(),
                sourceDoctor.getName(),
                sourceDoctor.getSpecialization(),
                sourceDoctor.getAvailability()
        );
    }
}
