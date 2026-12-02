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
     * Application entry point for the East Asia Countries management program.
     */
    public static void main(String [] argsArray) {
        Main app = new Main();

        // Launch instance workflow to avoid static state fields in Main.
        app.run();
    }

    /**
     * Displays the interactive menu loop and dispatches each selected workflow once.
     */
    private void run() {
        CountryController countryController = new CountryController();
        int menuChoice = 0;
        boolean isRunning = true;

        // Open Scanner with try-with-resources to guarantee stream closure.
        try (Scanner inputScanner = new Scanner(System.in)) {
            while (isRunning) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = this.readMenuChoice(inputScanner);

                // Route user selection to its dedicated workflow calling controller once.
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
     * Collects country fields from the console and invokes controller add once.
     */
    private void runAddCountryWorkflow(
            Scanner inputScanner,
            CountryController countryController) {
        String countryCode = "";
        String countryName = "";
        double totalArea = 0.0;
        String countryTerrain = "";
        CountryRequestDTO requestDto = null;

        // Prompt and validate each required country attribute.
        countryCode = this.readNonEmptyString(inputScanner, Message.PROMPT_COUNTRY_CODE);
        countryName = this.readNonEmptyString(inputScanner, Message.PROMPT_COUNTRY_NAME);
        totalArea = this.readPositiveDouble(inputScanner, Message.PROMPT_TOTAL_AREA);
        countryTerrain = this.readNonEmptyString(inputScanner, Message.PROMPT_COUNTRY_TERRAIN);

        // Pack validated input into DTO and invoke controller once.
        requestDto = new CountryRequestDTO(
                countryCode,
                countryName,
                totalArea,
                countryTerrain);
        countryController.handleAddCountry(requestDto);
    }

    /**
     * Collects a search keyword from the console and invokes controller search once.
     */
    private void runSearchCountryWorkflow(
            Scanner inputScanner,
            CountryController countryController) {
        String searchKeyword = "";
        CountryRequestDTO requestDto = null;

        // Prompt for non-empty search text and invoke controller once.
        searchKeyword = this.readNonEmptyString(inputScanner, Message.PROMPT_SEARCH_NAME);
        requestDto = new CountryRequestDTO(searchKeyword);
        countryController.handleSearchCountryByName(requestDto);
    }

    /**
     * Repeatedly prompts until the user enters a valid menu choice within [1, 5].
     */
    private int readMenuChoice(Scanner inputScanner) {
        int parsedChoice = 0;
        String rawInput = "";
        boolean isValid = false;

        // Loop until integer input falls within configured menu bounds.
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
     * Repeatedly prompts until the user enters a non-empty string.
     */
    private String readNonEmptyString(Scanner inputScanner, String promptText) {
        String parsedText = "";
        String rawInput = "";
        boolean isValid = false;

        // Loop until trimmed input contains at least one character.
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
     * Repeatedly prompts until the user enters a finite number strictly greater than zero.
     */
    private double readPositiveDouble(Scanner inputScanner, String promptText) {
        double parsedValue = 0.0;
        String rawInput = "";
        boolean isValid = false;

        // Loop until input parses as a positive floating-point number.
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
