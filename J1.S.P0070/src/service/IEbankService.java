package service;

import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import exception.EbankBusinessException;

public interface IEbankService {

    /**
     * Xac thuc thong tin dang nhap va captcha, luu phien va tra ve ket qua.
     */
    LoginResponseDTO authenticate(LoginRequestDTO requestDTO) throws EbankBusinessException;
}
