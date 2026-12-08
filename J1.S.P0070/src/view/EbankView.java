package view;

import dto.LoginResponseDTO;

public class EbankView {

    private LoginResponseDTO responseDto = null;

    // Khoi tao EbankView mac dinh
    public EbankView() {
    }

    // Nhan du lieu phan hoi dang nhap tu Controller qua setter
    public void setResponseDto(LoginResponseDTO newResponseDto) {
        this.responseDto = newResponseDto;
    }

    // Hien thi ket qua dang nhap ra man hinh 1 lan
    public void display() {
        // Chi in khi doi tuong phan hoi da duoc gan
        if (this.responseDto != null) {
            System.out.println(this.responseDto.getResultMessage());
        }
    }
}
