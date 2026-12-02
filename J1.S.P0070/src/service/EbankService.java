package service;

import constants.Constants;
import constants.Message;
import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import exception.EbankBusinessException;
import exception.InvalidInputException;
import java.util.Locale;
import model.Account;
import repository.IEbankRepository;
import utils.Validation;

public class EbankService implements IEbankService {

    private final IEbankRepository ebankRepository;

    /**
     * Khoi tao EbankService voi phu thuoc repository.
     */
    public EbankService(IEbankRepository newEbankRepository) {
        // Luu repository duoc tiem vao de ghi nhan cac phien dang nhap.
        this.ebankRepository = newEbankRepository;
    }

    /**
     * Kiem tra quy tac dang nhap theo ngon ngu da chon va luu phien.
     */
    @Override
    public LoginResponseDTO authenticate(
            LoginRequestDTO requestDTO) throws EbankBusinessException {
        Locale targetLocale = null;
        String validAccount = "";
        String validPassword = "";
        String successMessage = "";
        String accountLabel = "";
        String sessionCountLabel = "";
        int totalSessionCount = 0;
        Account authenticatedAccount = null;

        // Kiem tra chong truong hop du lieu yeu cau bi thieu.
        if (requestDTO == null) {
            throw new EbankBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Xac dinh ngon ngu muc tieu, mac dinh la tieng Anh neu bo trong.
        targetLocale = requestDTO.getLocale();
        if (targetLocale == null) {
            targetLocale = Locale.forLanguageTag(Constants.LOCALE_ENGLISH);
        }

        // Kiem tra lai so tai khoan, mat khau va captcha tai tang nghiep vu.
        try {
            validAccount = Validation.validateAccountNumber(
                    requestDTO.getAccountNumber(),
                    targetLocale);
            validPassword = Validation.validatePassword(
                    requestDTO.getPassword(),
                    targetLocale);
            Validation.validateCaptcha(
                    requestDTO.getInputCaptcha(),
                    requestDTO.getGeneratedCaptcha(),
                    targetLocale);
        } catch (InvalidInputException ex) {
            throw new EbankBusinessException(ex.getMessage());
        }

        // Luu phien da xac thuc vao repository va lay nhan theo ngon ngu.
        authenticatedAccount = new Account(
                validAccount,
                validPassword,
                targetLocale.getLanguage());
        this.ebankRepository.saveAccount(authenticatedAccount);
        totalSessionCount = this.ebankRepository.countAccountList();

        successMessage = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_SUCCESS_LOGIN);
        accountLabel = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_LABEL_ACCOUNT_LOGGED);
        sessionCountLabel = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_LABEL_SESSION_COUNT);

        return new LoginResponseDTO(
                true,
                successMessage,
                accountLabel,
                validAccount,
                sessionCountLabel,
                totalSessionCount);
    }
}
