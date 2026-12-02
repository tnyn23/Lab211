package repository;

import java.util.Map;
import model.Doctor;

public interface IDoctorRepository {

    /**
     * Kiem tra khoa ma bac si da chuan hoa co ton tai trong kho luu tru khong.
     */
    boolean existsByCode(String codeKey);

    /**
     * Tim bac si theo khoa ma da chuan hoa, tra ve null neu khong thay.
     */
    Doctor findByCode(String codeKey);

    /**
     * Luu moi hoac ghi de ban ghi bac si theo khoa ma da chuan hoa.
     */
    void saveDoctor(String codeKey, Doctor newDoctor);

    /**
     * Xoa ban ghi bac si theo khoa ma da chuan hoa va tra ve ket qua.
     */
    boolean deleteByCode(String codeKey);

    /**
     * Tra ve ban sao toan bo bac si va giu nguyen thu tu them vao.
     */
    Map<String, Doctor> findAllDoctorMap();
}
