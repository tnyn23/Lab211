package main;

import constants.Constants;
import constants.Message;
import controller.DoctorController;
import dto.DoctorRequestDTO;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Entry point coordinating menu input, RequestDTO creation, and controller calls.
     */
    public static void main(String [] argsArray) {
        DoctorController doctorController = new DoctorController();
        DoctorRequestDTO requestDto = null;
        int menuChoice = 0;

        // Open scanner with try-with-resources to close resource safely.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Run menu loop until user selects Exit.
            while (menuChoice != Constants.MENU_EXIT) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD_DOCTOR,
                        Constants.MENU_EXIT
                );

                // Route selected option to a single controller call per workflow.
                switch (menuChoice) {
                    case Constants.MENU_ADD_DOCTOR:
                        requestDto = Main.readAddDoctorRequestDto(inputScanner);
                        doctorController.handleAddDoctor(requestDto);
                        break;
                    case Constants.MENU_UPDATE_DOCTOR:
                        requestDto = Main.readUpdateDoctorRequestDto(inputScanner);
                        doctorController.handleUpdateDoctor(requestDto);
                        break;
                    case Constants.MENU_DELETE_DOCTOR:
                        requestDto = Main.readDeleteDoctorRequestDto(inputScanner);
                        doctorController.handleDeleteDoctor(requestDto);
                        break;
                    case Constants.MENU_SEARCH_DOCTOR:
                        requestDto = Main.readSearchDoctorRequestDto(inputScanner);
                        doctorController.handleSearchDoctor(requestDto);
                        break;
                    case Constants.MENU_EXIT:
                        break;
                    default:
                        break;
                }
            }
        }
    }

    /**
     * Reads and validates all fields required to add a new doctor.
     */
    private static DoctorRequestDTO readAddDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO addRequestDto = new DoctorRequestDTO();
        String code = "";
        String name = "";
        String specialization = "";
        int availability = 0;

        // Print section header and read required text fields.
        System.out.println(Message.HEADER_ADD);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        name = Main.readNonEmptyText(inputScanner, Message.PROMPT_NAME);
        specialization = Main.readNonEmptyText(
                inputScanner,
                Message.PROMPT_SPECIALIZATION
        );

        // Read non-negative integer availability.
        System.out.println(Message.PROMPT_AVAILABILITY);
        availability = Main.readIntInRange(
                inputScanner,
                Constants.MIN_AVAILABILITY,
                Integer.MAX_VALUE
        );

        // Populate request DTO with normalized values.
        addRequestDto.setCode(code);
        addRequestDto.setName(Validation.formatProperText(name));
        addRequestDto.setSpecialization(Validation.formatProperText(specialization));
        addRequestDto.setAvailability(Integer.valueOf(availability));

        return addRequestDto;
    }

    /**
     * Reads code and optional replacement fields for updating a doctor.
     */
    private static DoctorRequestDTO readUpdateDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO updateRequestDto = new DoctorRequestDTO();
        String code = "";
        String rawName = "";
        String rawSpecialization = "";
        Integer newAvailability = null;

        // Print header and read target doctor code.
        System.out.println(Message.HEADER_UPDATE);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        updateRequestDto.setCode(code);

        // Read optional name (blank keeps existing value).
        System.out.println(Message.PROMPT_UPDATE_NAME);
        rawName = inputScanner.nextLine().trim();

        // Format and store name only when user enters a replacement.
        if (!rawName.isEmpty()) {
            updateRequestDto.setName(Validation.formatProperText(rawName));
        }

        // Read optional specialization (blank keeps existing value).
        System.out.println(Message.PROMPT_UPDATE_SPEC);
        rawSpecialization = inputScanner.nextLine().trim();

        // Format and store specialization only when user enters a replacement.
        if (!rawSpecialization.isEmpty()) {
            updateRequestDto.setSpecialization(
                    Validation.formatProperText(rawSpecialization)
            );
        }

        // Read optional non-negative availability.
        newAvailability = Main.readOptionalAvailability(inputScanner);
        updateRequestDto.setAvailability(newAvailability);

        return updateRequestDto;
    }

    /**
     * Reads the doctor code to be deleted and wraps it in a RequestDTO.
     */
    private static DoctorRequestDTO readDeleteDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO deleteRequestDto = new DoctorRequestDTO();
        String code = "";

        // Print header and read required code.
        System.out.println(Message.HEADER_DELETE);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        deleteRequestDto.setCode(code);

        return deleteRequestDto;
    }

    /**
     * Reads search text (blank allowed to list all doctors) into a RequestDTO.
     */
    private static DoctorRequestDTO readSearchDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO searchRequestDto = new DoctorRequestDTO();
        String keyword = "";

        // Print header and read keyword without rejecting empty string.
        System.out.println(Message.HEADER_SEARCH);
        System.out.println(Message.PROMPT_SEARCH_TEXT);
        keyword = inputScanner.nextLine().trim();
        searchRequestDto.setSearchText(keyword);

        return searchRequestDto;
    }

    /**
     * Loops until user enters a non-blank text string.
     */
    private static String readNonEmptyText(Scanner inputScanner, String promptText) {
        String resultText = "";
        String rawInput = "";
        boolean isValid = false;

        // Repeat prompt until string is non-empty after trimming.
        while (!isValid) {
            System.out.println(promptText);
            rawInput = inputScanner.nextLine();

            // Validate non-empty text and report input error if blank.
            try {
                resultText = Validation.parseNonEmptyString(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return resultText;
    }

    /**
     * Loops until user enters an integer within [minValue, maxValue].
     */
    private static int readIntInRange(Scanner inputScanner, int minValue, int maxValue) {
        int resultValue = 0;
        String rawInput = "";
        boolean isValid = false;

        // Repeat until input parses cleanly inside [minValue, maxValue].
        while (!isValid) {
            rawInput = inputScanner.nextLine();

            // Parse and validate range, printing error message on failure.
            try {
                resultValue = Validation.parseIntInRange(rawInput, minValue, maxValue);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return resultValue;
    }

    /**
     * Loops until user enters blank (null) or a valid non-negative integer.
     */
    private static Integer readOptionalAvailability(Scanner inputScanner) {
        Integer resultValue = null;
        String rawInput = "";
        boolean isValid = false;

        // Repeat until user leaves blank or enters an integer >= 0.
        while (!isValid) {
            System.out.println(Message.PROMPT_UPDATE_AVAIL);
            rawInput = inputScanner.nextLine();

            // Validate optional integer and report errors until valid.
            try {
                resultValue = Validation.parseOptionalIntInRange(
                        rawInput,
                        Constants.MIN_AVAILABILITY,
                        Integer.MAX_VALUE
                );
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return resultValue;
    }
}
