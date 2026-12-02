package service;

import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import exception.EbankBusinessException;

public interface IEbankService {

    /**
     * Validates login credentials and captcha, records session, and returns response.
     */
    LoginResponseDTO authenticate(LoginRequestDTO requestDTO) throws EbankBusinessException;
}
