package main;

import constants.Constants;
import constants.Message;
import controller.EbankController;
import dto.LoginRequestDTO;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Locale;
import java.util.Scanner;
import utils.CaptchaUtils;
import utils.Validation;

public class Main {

    /**
     * Diem vao chuong trinh khoi chay luong dang nhap Ebank tren console.
     */
    public static void main(String [] argsArray) {
        Main application = new Main();

        // Chay luong tren doi tuong instance de khong dung trang thai static.
        application.run();
    }

    /**
     * Chay vong lap menu chinh va dieu phoi thao tac sang EbankController.
     */
    private void run() {
        EbankController ebankController = new EbankController();
        boolean isRunning = true;
        int selectedChoice = 0;

        // Quan ly vong doi Scanner console bang try-with-resources.
        try (Scanner inputScanner = new Scanner(System.in)) {
            while (isRunning) {
                System.out.println(Message.MAIN_MENU);
                selectedChoice = readMenuChoice(inputScanner);

                // Dieu huong lua chon sang dang nhap tieng Viet, tieng Anh hoac thoat.
                switch (selectedChoice) {
                    case Constants.MENU_VIETNAMESE:
                        processLoginWorkflow(
                                inputScanner,
                                ebankController,
                                Locale.forLanguageTag(Constants.LOCALE_VIETNAMESE));
                        break;
                    case Constants.MENU_ENGLISH:
                        processLoginWorkflow(
                                inputScanner,
                                ebankController,
                                Locale.forLanguageTag(Constants.LOCALE_ENGLISH));
                        break;
                    case Constants.MENU_EXIT:
                        System.out.println(Message.INFO_EXIT);
                        isRunning = false;
                        break;
                    default:
                        break;
                }
            }
        }
    }

    /**
     * Yeu cau nhap cho den khi chon muc menu hop le tu 1 den 3.
     */
    private int readMenuChoice(Scanner inputScanner) {
        String rawInput = "";
        int parsedChoice = 0;
        boolean isValid = false;

        // Lap cho den khi so nguyen nhap vao nam trong mien menu hop le.
        while (!isValid) {
            System.out.print(Message.PROMPT_MENU_CHOICE);
            rawInput = inputScanner.nextLine();

            try {
                parsedChoice = Validation.parseIntegerInRange(
                        rawInput,
                        Constants.MENU_VIETNAMESE,
                        Constants.MENU_EXIT,
                        Message.ERROR_MENU_RANGE);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return parsedChoice;
    }

    /**
     * Thu thap du lieu dang nhap theo ngon ngu va goi EbankController mot lan.
     */
    private void processLoginWorkflow(
            Scanner inputScanner,
            EbankController ebankController,
            Locale targetLocale) {
        String headerText = "";
        String accountNumber = "";
        String password = "";
        String generatedCaptcha = "";
        String inputCaptcha = "";
        LoginRequestDTO loginRequestDTO = null;

        // Hien thi tieu de muc dang nhap theo ngon ngu da chon.
        headerText = Validation.getLocalizedMessage(targetLocale, Message.KEY_HEADER_LOGIN);
        System.out.println(headerText);

        // Doc va kiem tra lan luot so tai khoan, mat khau va ma captcha.
        accountNumber = readValidAccountNumber(inputScanner, targetLocale);
        password = readValidPassword(inputScanner, targetLocale);
        generatedCaptcha = CaptchaUtils.generateCaptcha(Constants.CAPTCHA_LENGTH);
        inputCaptcha = readValidCaptcha(inputScanner, generatedCaptcha, targetLocale);

        // Dong goi RequestDTO va goi controller dung mot lan cho luong nay.
        loginRequestDTO = new LoginRequestDTO(
                targetLocale,
                accountNumber,
                password,
                generatedCaptcha,
                inputCaptcha);
        ebankController.handleLogin(loginRequestDTO);
    }

    /**
     * Yeu cau nhap cho den khi so tai khoan hop le gom dung 10 chu so.
     */
    private String readValidAccountNumber(Scanner inputScanner, Locale targetLocale) {
        String promptText = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_PROMPT_ACCOUNT);
        String rawInput = "";
        String validAccount = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi so tai khoan dung dinh dang 10 chu so.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                validAccount = Validation.validateAccountNumber(rawInput, targetLocale);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validAccount;
    }

    /**
     * Yeu cau nhap cho den khi mat khau hop le 8-31 ky tu gom chu va so.
     */
    private String readValidPassword(Scanner inputScanner, Locale targetLocale) {
        String promptText = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_PROMPT_PASSWORD);
        String rawInput = "";
        String validPassword = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi mat khau dai 8-31 ky tu co ca chu va so.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                validPassword = Validation.validatePassword(rawInput, targetLocale);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validPassword;
    }

    /**
     * Hien thi ma captcha da sinh va yeu cau nhap den khi trung khop.
     */
    private String readValidCaptcha(
            Scanner inputScanner,
            String generatedCaptcha,
            Locale targetLocale) {
        String captchaLabel = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_LABEL_CAPTCHA);
        String promptText = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_PROMPT_CAPTCHA);
        StringBuilder captchaDisplayBuilder = new StringBuilder();
        String rawInput = "";
        String validCaptcha = "";
        boolean isValid = false;

        // Hien thi ma captcha da sinh mot lan truoc khi yeu cau nhap.
        captchaDisplayBuilder.append(captchaLabel);
        captchaDisplayBuilder.append(generatedCaptcha);
        System.out.println(captchaDisplayBuilder.toString());

        // Lap lai yeu cau cho den khi nguoi dung nhap dung ma captcha.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                validCaptcha = Validation.validateCaptcha(
                        rawInput,
                        generatedCaptcha,
                        targetLocale);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validCaptcha;
    }
}
