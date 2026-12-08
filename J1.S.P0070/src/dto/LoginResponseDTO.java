package dto;

public class LoginResponseDTO {

    private final String resultMessage;

    // Khoi tao ket qua phan hoi dang nhap tra ve cho View
    public LoginResponseDTO(String newResultMessage) {
        this.resultMessage = newResultMessage;
    }

    // Lay chuoi thong bao ket qua dang nhap theo ngon ngu
    public String getResultMessage() {
        return this.resultMessage;
    }
}
