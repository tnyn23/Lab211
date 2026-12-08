package controller;

import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import service.EbankService;
import view.EbankView;

public class EbankController {

    private final EbankService service = new EbankService();
    private final EbankView view = new EbankView();

    // Khoi tao EbankController mac dinh
    public EbankController() {
    }

    // Goi Service xac thuc va day ket qua sang View hien thi 1 lan
    public void login(LoginRequestDTO dto) {
        LoginResponseDTO response = this.service.authenticate(dto);

        this.view.setResponseDto(response);
        this.view.display();
    }
}
