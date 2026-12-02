package repository;

import java.util.LinkedHashMap;
import java.util.Map;
import model.Doctor;

public class DoctorRepository implements IDoctorRepository {

    private final Map<String, Doctor> doctorMap = new LinkedHashMap<>();

    /**
     * Kiem tra khoa ma bac si da chuan hoa co ton tai trong doctorMap hay khong.
     */
    @Override
    public boolean existsByCode(String codeKey) {
        boolean isFound = false;

        // Chi kiem tra ton tai trong map khi khoa khac null.
        if (codeKey != null) {
            isFound = this.doctorMap.containsKey(codeKey);
        }

        return isFound;
    }

    /**
     * Lay bac si duoc luu theo khoa ma da chuan hoa.
     */
    @Override
    public Doctor findByCode(String codeKey) {
        Doctor matchedDoctor = null;

        // Tra cuu ban ghi bac si khi khoa khac null.
        if (codeKey != null) {
            matchedDoctor = this.doctorMap.get(codeKey);
        }

        return matchedDoctor;
    }

    /**
     * Them moi hoac cap nhat ban ghi bac si trong doctorMap.
     */
    @Override
    public void saveDoctor(String codeKey, Doctor newDoctor) {
        // Luu thuc the bac si theo khoa chu in hoa da chuan hoa.
        this.doctorMap.put(codeKey, newDoctor);
    }

    /**
     * Xoa bac si ung voi codeKey neu ton tai trong map.
     */
    @Override
    public boolean deleteByCode(String codeKey) {
        boolean isDeleted = false;

        // Chi xoa ban ghi khi khoa da chuan hoa ton tai trong map.
        if ((codeKey != null) && this.doctorMap.containsKey(codeKey)) {
            this.doctorMap.remove(codeKey);
            isDeleted = true;
        }

        return isDeleted;
    }

    /**
     * Tra ve ban sao LinkedHashMap cua toan bo bac si dang luu tru.
     */
    @Override
    public Map<String, Doctor> findAllDoctorMap() {
        // Tra ve ban sao de bao ve tinh dong goi cua map noi bo.
        return new LinkedHashMap<>(this.doctorMap);
    }
}
