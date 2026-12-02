package view;

import dto.LoginResponseDTO;

public class EbankView {

    private String displayMessage = "";
    private LoginResponseDTO loginResponseDTO = null;

    /**
     * Gan thong bao dang chuoi de hien thi va xoa DTO truoc do.
     */
    public void setDisplayMessage(String newDisplayMessage) {
        // Gan thuoc tinh thong bao va xoa tham chieu DTO phan hoi.
        this.displayMessage = newDisplayMessage;
        this.loginResponseDTO = null;
    }

    /**
     * Gan LoginResponseDTO de hien thi va xoa thong bao dang chuoi.
     */
    public void setLoginResponseDTO(LoginResponseDTO newLoginResponseDTO) {
        // Gan thuoc tinh DTO va xoa bo dem thong bao dang chuoi.
        this.loginResponseDTO = newLoginResponseDTO;
        this.displayMessage = "";
    }

    /**
     * Ghep toan bo noi dung bang StringBuilder va in ra console mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Dinh dang DTO phan hoi co cau truc hoac hien thi thong bao chuoi.
        if (this.loginResponseDTO != null) {
            outputBuilder.append(this.loginResponseDTO.getStatusMessage());

            if (this.loginResponseDTO.isLoginSuccess()) {
                outputBuilder.append("\n");
                outputBuilder.append(this.loginResponseDTO.getAccountLabel());
                outputBuilder.append(this.loginResponseDTO.getAccountNumber());
                outputBuilder.append("\n");
                outputBuilder.append(this.loginResponseDTO.getSessionCountLabel());
                outputBuilder.append(this.loginResponseDTO.getTotalSessionCount());
            }
        } else {
            outputBuilder.append(this.displayMessage);
        }

        // In toan bo ket qua da ghep dung mot lan cho moi luong.
        System.out.println(outputBuilder.toString());
    }
}
