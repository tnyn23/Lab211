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
     * Constructs EbankService with its repository dependency.
     */
    public EbankService(IEbankRepository newEbankRepository) {
        // Store injected repository for saving login sessions.
        this.ebankRepository = newEbankRepository;
    }

    /**
     * Enforces login validation rules in the selected locale and persists the session.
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

        // Guard against missing request payload.
        if (requestDTO == null) {
            throw new EbankBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Resolve target locale, falling back to English when omitted.
        targetLocale = requestDTO.getLocale();
        if (targetLocale == null) {
            targetLocale = Locale.forLanguageTag(Constants.LOCALE_ENGLISH);
        }

        // Re-validate account number, password, and captcha at business boundary.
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

        // Persist authenticated session in repository and gather localized labels.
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
