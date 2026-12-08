package service;

import constants.Constants;
import constants.Message;
import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import java.util.Locale;
import java.util.ResourceBundle;
import model.Account;
import repository.AccountRepository;
import repository.IAccountRepository;

public class EbankService {

    // Phu thuoc vao interface IAccountRepository (D trong SOLID)
    private final IAccountRepository accountRepository;

    // Khoi tao EbankService voi AccountRepository mac dinh
    public EbankService() {
        this.accountRepository = new AccountRepository();
    }

    // Xac thuc tai khoan va lay thong bao ket qua theo ngon ngu da chon
    public LoginResponseDTO authenticate(LoginRequestDTO dto) {
        Locale locale = Locale.forLanguageTag(dto.getLanguageCode());
        ResourceBundle bundle = ResourceBundle.getBundle(
                Constants.BUNDLE_BASE,
                locale
        );
        Account matched = this.accountRepository.findByCredentials(
                dto.getAccountNumber(),
                dto.getPassword()
        );
        String resultText = "";

        // Tra ve thong bao thanh cong hoac that bai tu ResourceBundle
        if (matched != null) {
            resultText = bundle.getString(Message.KEY_LOGIN_SUCCESS);
        } else {
            // Lay thong bao dang nhap that bai khi sai tai khoan hoac mat khau
            resultText = bundle.getString(Message.KEY_LOGIN_FAIL);
        }

        return new LoginResponseDTO(resultText);
    }
}
