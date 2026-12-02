package main;

import constants.Constants;
import constants.Message;
import controller.CountryController;
import dto.CountryRequestDTO;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Diem vao chinh cua chuong trinh quan ly cac quoc gia Dong A.
     */
    public static void main(String [] argsArray) {
        Main app = new Main();

        // Khoi chay luong doi tuong de tranh dung bien static trong Main.
        app.run();
    }

    /**
     * Hien thi vong lap menu tuong tac va goi tung luong xu ly mot lan.
     */
    private void run() {
        CountryController countryController = new CountryController();
        int menuChoice = 0;
        boolean isRunning = true;

        // Mo Scanner bang try-with-resources de dam bao luon dong luong nhap.
        try (Scanner inputScanner = new Scanner(System.in)) {
            while (isRunning) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = this.readMenuChoice(inputScanner);

                // Dieu huong lua chon toi luong tuong ung va goi controller mot lan.
                switch (menuChoice) {
                    case Constants.MENU_ADD_COUNTRY:
                        this.runAddCountryWorkflow(inputScanner, countryController);
                        break;
                    case Constants.MENU_DISPLAY_ALL:
                        countryController.handleDisplayAllCountries();
                        break;
                    case Constants.MENU_SEARCH_COUNTRY:
                        this.runSearchCountryWorkflow(inputScanner, countryController);
                        break;
                    case Constants.MENU_SORT_COUNTRY:
                        countryController.handleDisplaySortedCountries();
                        break;
                    case Constants.MENU_EXIT:
                        System.out.println(Message.INFO_EXIT);
                        isRunning = false;
                        break;
                    default:
                        System.out.println(Message.ERROR_MENU_RANGE);
                        break;
                }
            }
        }
    }

    /**
     * Thu thap thong tin quoc gia tu ban phim va goi controller them mot lan.
     */
    private void runAddCountryWorkflow(
            Scanner inputScanner,
            CountryController countryController) {
        String countryCode = "";
        String countryName = "";
        double totalArea = 0.0;
        String countryTerrain = "";
        CountryRequestDTO requestDto = null;

        // Nhap va kiem tra hop le tung thuoc tinh bat buoc cua quoc gia.
        countryCode = this.readNonEmptyString(inputScanner, Message.PROMPT_COUNTRY_CODE);
        countryName = this.readNonEmptyString(inputScanner, Message.PROMPT_COUNTRY_NAME);
        totalArea = this.readPositiveDouble(inputScanner, Message.PROMPT_TOTAL_AREA);
        countryTerrain = this.readNonEmptyString(inputScanner, Message.PROMPT_COUNTRY_TERRAIN);

        // Dong goi du lieu da kiem tra vao DTO va goi controller mot lan.
        requestDto = new CountryRequestDTO(
                countryCode,
                countryName,
                totalArea,
                countryTerrain);
        countryController.handleAddCountry(requestDto);
    }

    /**
     * Thu thap tu khoa tim kiem tu ban phim va goi controller tim kiem mot lan.
     */
    private void runSearchCountryWorkflow(
            Scanner inputScanner,
            CountryController countryController) {
        String searchKeyword = "";
        CountryRequestDTO requestDto = null;

        // Yeu cau nhap tu khoa khong rong va goi controller mot lan.
        searchKeyword = this.readNonEmptyString(inputScanner, Message.PROMPT_SEARCH_NAME);
        requestDto = new CountryRequestDTO(searchKeyword);
        countryController.handleSearchCountryByName(requestDto);
    }

    /**
     * Lap lai yeu cau nhap cho den khi nhan duoc lua chon menu hop le trong [1, 5].
     */
    private int readMenuChoice(Scanner inputScanner) {
        int parsedChoice = 0;
        String rawInput = "";
        boolean isValid = false;

        // Lap cho den khi so nguyen nhap vao nam trong pham vi menu.
        while (!isValid) {
            System.out.print(Message.PROMPT_MENU_CHOICE);
            rawInput = inputScanner.nextLine();

            try {
                parsedChoice = Validation.parseIntInRange(
                        rawInput,
                        Constants.MENU_MIN_CHOICE,
                        Constants.MENU_MAX_CHOICE);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return parsedChoice;
    }

    /**
     * Lap lai yeu cau nhap cho den khi nguoi dung nhap chuoi khong rong.
     */
    private String readNonEmptyString(Scanner inputScanner, String promptText) {
        String parsedText = "";
        String rawInput = "";
        boolean isValid = false;

        // Lap cho den khi chuoi sau khi cat khoang trang co it nhat mot ky tu.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                parsedText = Validation.parseNonEmptyString(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return parsedText;
    }

    /**
     * Lap lai yeu cau nhap cho den khi nhan duoc so thuc huu han lon hon 0.
     */
    private double readPositiveDouble(Scanner inputScanner, String promptText) {
        double parsedValue = 0.0;
        String rawInput = "";
        boolean isValid = false;

        // Lap cho den khi chuoi nhap chuyen doi duoc thanh so thuc duong.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                parsedValue = Validation.parsePositiveDouble(rawInput);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return parsedValue;
    }
}
