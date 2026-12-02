package main;

import constants.Constants;
import constants.Message;
import controller.DoctorController;
import dto.DoctorDto;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Entry point coordinating menu input, DTO creation, and controller calls.
     */
    public static void main(String [] argsArray) {
        DoctorController doctorController = new DoctorController();
        int menuChoice = 0;

        // Open scanner with try-with-resources to close resource safely.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Run menu loop until user selects Exit.
            while (menuChoice != Constants.MENU_EXIT) {
                doctorController.showMainMenu();
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD_DOCTOR,
                        Constants.MENU_EXIT
                );

                // Route selected option to the corresponding controller flow.
                switch (menuChoice) {
                    case Constants.MENU_ADD_DOCTOR:
                        DoctorDto addDto = Main.readAddDoctorDto(inputScanner);
                        doctorController.handleAddDoctor(addDto);
                        break;
                    case Constants.MENU_UPDATE_DOCTOR:
                        DoctorDto updateDto = Main.readUpdateDoctorDto(
                                inputScanner,
                                doctorController
                        );
                        doctorController.handleUpdateDoctor(updateDto);
                        break;
                    case Constants.MENU_DELETE_DOCTOR:
                        DoctorDto deleteDto = Main.readDeleteDoctorDto(inputScanner);
                        doctorController.handleDeleteDoctor(deleteDto);
                        break;
                    case Constants.MENU_SEARCH_DOCTOR:
                        DoctorDto searchDto = Main.readSearchDoctorDto(inputScanner);
                        doctorController.handleSearchDoctor(searchDto);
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
    private static DoctorDto readAddDoctorDto(Scanner inputScanner) {
        DoctorDto addDto = new DoctorDto();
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

        // Populate DTO with normalized values.
        addDto.setCode(code);
        addDto.setName(Validation.formatProperText(name));
        addDto.setSpecialization(Validation.formatProperText(specialization));
        addDto.setAvailability(Integer.valueOf(availability));

        return addDto;
    }

    /**
     * Reads code and optional replacement fields for updating a doctor.
     */
    private static DoctorDto readUpdateDoctorDto(Scanner inputScanner,
            DoctorController doctorController) {
        DoctorDto updateDto = new DoctorDto();
        String code = "";
        String rawName = "";
        String rawSpecialization = "";
        Integer newAvailability = null;

        // Print header and read target doctor code.
        System.out.println(Message.HEADER_UPDATE);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        updateDto.setCode(code);

        // Skip optional fields when target code does not exist.
        if (!doctorController.existsByCode(code)) {
            return updateDto;
        }

        // Read optional name and specialization (blank keeps old value).
        System.out.println(Message.PROMPT_UPDATE_NAME);
        rawName = inputScanner.nextLine().trim();

        if (!rawName.isEmpty()) {
            updateDto.setName(Validation.formatProperText(rawName));
        }

        System.out.println(Message.PROMPT_UPDATE_SPEC);
        rawSpecialization = inputScanner.nextLine().trim();

        if (!rawSpecialization.isEmpty()) {
            updateDto.setSpecialization(Validation.formatProperText(rawSpecialization));
        }

        // Read optional non-negative availability.
        newAvailability = Main.readOptionalAvailability(inputScanner);
        updateDto.setAvailability(newAvailability);

        return updateDto;
    }

    /**
     * Reads the doctor code to be deleted and wraps it in a DTO.
     */
    private static DoctorDto readDeleteDoctorDto(Scanner inputScanner) {
        DoctorDto deleteDto = new DoctorDto();
        String code = "";

        // Print header and read required code.
        System.out.println(Message.HEADER_DELETE);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        deleteDto.setCode(code);

        return deleteDto;
    }

    /**
     * Reads search text (blank allowed to list all doctors) into a DTO.
     */
    private static DoctorDto readSearchDoctorDto(Scanner inputScanner) {
        DoctorDto searchDto = new DoctorDto();
        String keyword = "";

        // Print header and read keyword without rejecting empty string.
        System.out.println(Message.HEADER_SEARCH);
        System.out.println(Message.PROMPT_SEARCH_TEXT);
        keyword = inputScanner.nextLine().trim();
        searchDto.setSearchText(keyword);

        return searchDto;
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
