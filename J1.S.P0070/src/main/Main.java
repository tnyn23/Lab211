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
     * Application entry point launching the Ebank Login console workflow.
     */
    public static void main(String [] argsArray) {
        Main application = new Main();

        // Start instance workflow without relying on static state.
        application.run();
    }

    /**
     * Runs the main menu loop and dispatches user actions to EbankController.
     */
    private void run() {
        EbankController ebankController = new EbankController();
        boolean isRunning = true;
        int selectedChoice = 0;

        // Manage console Scanner lifecycle with try-with-resources.
        try (Scanner inputScanner = new Scanner(System.in)) {
            while (isRunning) {
                System.out.println(Message.MAIN_MENU);
                selectedChoice = readMenuChoice(inputScanner);

                // Route menu selection to Vietnamese login, English login, or exit.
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
     * Prompts until the user enters a valid menu option between 1 and 3.
     */
    private int readMenuChoice(Scanner inputScanner) {
        String rawInput = "";
        int parsedChoice = 0;
        boolean isValid = false;

        // Loop until integer input falls within the valid menu range.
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
     * Collects localized login inputs and invokes EbankController once.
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

        // Display localized login section header.
        headerText = Validation.getLocalizedMessage(targetLocale, Message.KEY_HEADER_LOGIN);
        System.out.println(headerText);

        // Read and validate account number, password, and captcha in sequence.
        accountNumber = readValidAccountNumber(inputScanner, targetLocale);
        password = readValidPassword(inputScanner, targetLocale);
        generatedCaptcha = CaptchaUtils.generateCaptcha(Constants.CAPTCHA_LENGTH);
        inputCaptcha = readValidCaptcha(inputScanner, generatedCaptcha, targetLocale);

        // Pack RequestDTO and call controller exactly once for this workflow.
        loginRequestDTO = new LoginRequestDTO(
                targetLocale,
                accountNumber,
                password,
                generatedCaptcha,
                inputCaptcha);
        ebankController.handleLogin(loginRequestDTO);
    }

    /**
     * Prompts until a valid 10-digit account number is entered.
     */
    private String readValidAccountNumber(Scanner inputScanner, Locale targetLocale) {
        String promptText = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_PROMPT_ACCOUNT);
        String rawInput = "";
        String validAccount = "";
        boolean isValid = false;

        // Repeat prompt until account number matches 10-digit format.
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
     * Prompts until a valid 8-31 character alphanumeric password is entered.
     */
    private String readValidPassword(Scanner inputScanner, Locale targetLocale) {
        String promptText = Validation.getLocalizedMessage(
                targetLocale,
                Message.KEY_PROMPT_PASSWORD);
        String rawInput = "";
        String validPassword = "";
        boolean isValid = false;

        // Repeat prompt until password has 8-31 chars with letters and digits.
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
     * Displays the generated captcha and prompts until user input matches it.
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

        // Display generated captcha challenge once before prompting input.
        captchaDisplayBuilder.append(captchaLabel);
        captchaDisplayBuilder.append(generatedCaptcha);
        System.out.println(captchaDisplayBuilder.toString());

        // Repeat prompt until user enters the exact generated captcha.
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
