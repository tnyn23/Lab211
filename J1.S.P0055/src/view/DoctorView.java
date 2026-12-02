package view;

import constants.Message;
import dto.DoctorResponseDTO;
import java.util.Map;

public class DoctorView {

    private Map<String, DoctorResponseDTO> doctorResponseMap = null;
    private String statusMessage = "";

    /**
     * Gan map DoctorResponseDTO de view hien thi.
     */
    public void setDoctorResponseMap(Map<String, DoctorResponseDTO> newDoctorResponseMap) {
        // Luu map bac si qua thuoc tinh cua lop thay vi tham so render.
        this.doctorResponseMap = newDoctorResponseMap;
    }

    /**
     * Gan thong bao trang thai hoac loi de view hien thi.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Luu thong bao trang thai qua thuoc tinh cua lop thay vi tham so render.
        this.statusMessage = newStatusMessage;
    }

    /**
     * Ghep toan bo noi dung bang StringBuilder va in ra console mot lan duy nhat.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Uu tien hien thi thong bao trang thai, nguoc lai hien thi bang ket qua.
        if ((this.statusMessage != null) && !this.statusMessage.isEmpty()) {
            outputBuilder.append(this.statusMessage);
        } else if ((this.doctorResponseMap == null) || this.doctorResponseMap.isEmpty()) {
            outputBuilder.append(Message.INFO_NO_RESULT);
        } else {
            outputBuilder.append(Message.TABLE_HEADER);

            // Noi tung dong bac si khop ket qua ngan cach bang ky tu xuong dong.
            for (DoctorResponseDTO currentDoctor : this.doctorResponseMap.values()) {
                outputBuilder.append("\n");
                outputBuilder.append(currentDoctor.toString());
            }
        }

        // In toan bo ket qua cua view dung mot lan duy nhat.
        System.out.println(outputBuilder.toString());
    }
}
