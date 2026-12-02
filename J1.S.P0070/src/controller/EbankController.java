package controller;

import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import exception.EbankBusinessException;
import repository.EbankRepository;
import service.EbankService;
import service.IEbankService;
import view.EbankView;

public class EbankController {

    private final IEbankService ebankService;
    private final EbankView ebankView;

    /**
     * Khoi tao EbankController voi repository, service va view mac dinh.
     */
    public EbankController() {
        // Gan phu thuoc mac dinh de Main tach biet khoi cac tang duoi.
        this(new EbankService(new EbankRepository()), new EbankView());
    }

    /**
     * Khoi tao EbankController voi service va view duoc truyen vao.
     */
    public EbankController(IEbankService newEbankService, EbankView newEbankView) {
        // Luu service va view duoc tiem phu thuoc.
        this.ebankService = newEbankService;
        this.ebankView = newEbankView;
    }

    /**
     * Xu ly mot luong dang nhap va hien thi ket qua mot lan.
     */
    public void handleLogin(LoginRequestDTO requestDTO) {
        LoginResponseDTO responseDTO = null;

        // Uy quyen xac thuc cho service va chuyen DTO/thong bao sang view.
        try {
            responseDTO = this.ebankService.authenticate(requestDTO);
            this.ebankView.setLoginResponseDTO(responseDTO);
        } catch (EbankBusinessException ex) {
            this.ebankView.setDisplayMessage(ex.getMessage());
        }

        // Hien thi view dung mot lan o cuoi luong dang nhap.
        this.ebankView.render();
    }
}
