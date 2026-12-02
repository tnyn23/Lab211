package main;

import constants.Constants;
import constants.Message;
import constants.TaskType;
import controller.TaskController;
import dto.TaskRequestDTO;
import exception.DateFormatException;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.time.LocalDate;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Application entry point coordinating menu input and single controller calls.
     */
    public static void main(String [] argsArray) {
        TaskController taskController = new TaskController();
        TaskRequestDTO requestDto = null;
        int menuChoice = 0;

        // Open scanner with try-with-resources to guarantee resource closure.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Run menu loop until user selects Exit.
            while (menuChoice != Constants.MENU_EXIT) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD_TASK,
                        Constants.MENU_EXIT
                );

                // Route user action to a single controller call per workflow.
                switch (menuChoice) {
                    case Constants.MENU_ADD_TASK:
                        requestDto = Main.readTaskRequestDto(inputScanner);
                        taskController.handleAddTask(requestDto);
                        break;
                    case Constants.MENU_DELETE_TASK:
                        requestDto = Main.readDeleteRequestDto(inputScanner);
                        taskController.handleDeleteTask(requestDto);
                        break;
                    case Constants.MENU_DISPLAY_TASK:
                        taskController.handleDisplayTasks();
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
     * Reads and validates all fields required to create a new TaskRequestDTO.
     */
    private static TaskRequestDTO readTaskRequestDto(Scanner inputScanner) {
        TaskRequestDTO newRequestDto = new TaskRequestDTO();
        String requirementName = "";
        String assignee = "";
        String reviewer = "";
        int typeId = 0;
        LocalDate taskDate = null;
        double planFrom = 0.0;
        double planTo = 0.0;

        // Print section header and read requirement name.
        System.out.println(Message.HEADER_ADD);
        requirementName = Main.readNonEmptyText(inputScanner, Message.PROMPT_NAME);
        newRequestDto.setRequirementName(Validation.formatProperName(requirementName));

        // Read and map numeric task type to enum.
        System.out.println(Message.PROMPT_TYPE);
        typeId = Main.readIntInRange(
                inputScanner,
                Constants.MIN_TASK_TYPE_ID,
                Constants.MAX_TASK_TYPE_ID
        );
        newRequestDto.setTaskType(TaskType.fromTypeId(typeId));

        // Read and validate strict date.
        taskDate = Main.readStrictDate(inputScanner);
        newRequestDto.setTaskDate(taskDate);

        // Read plan start and end times until From < To.
        while (true) {
            planFrom = Main.readPlanTime(inputScanner, Message.PROMPT_FROM);
            planTo = Main.readPlanTime(inputScanner, Message.PROMPT_TO);

            // Exit loop when start time is strictly earlier than end time.
            if (planFrom < planTo) {
                break;
            }

            System.out.println(Message.ERROR_TIME_ORDER);
        }

        newRequestDto.setPlanFrom(planFrom);
        newRequestDto.setPlanTo(planTo);

        // Read assignee and reviewer names.
        assignee = Main.readNonEmptyText(inputScanner, Message.PROMPT_ASSIGNEE);
        reviewer = Main.readNonEmptyText(inputScanner, Message.PROMPT_REVIEWER);
        newRequestDto.setAssignee(Validation.formatProperName(assignee));
        newRequestDto.setReviewer(Validation.formatProperName(reviewer));

        return newRequestDto;
    }

    /**
     * Reads a validated task Id and packs it into a TaskRequestDTO for deletion.
     */
    private static TaskRequestDTO readDeleteRequestDto(Scanner inputScanner) {
        TaskRequestDTO deleteRequestDto = new TaskRequestDTO();
        int targetId = 0;

        // Prompt for task Id and validate integer range.
        System.out.println(Message.HEADER_DELETE);
        System.out.println(Message.PROMPT_DELETE_ID);
        targetId = Main.readIntInRange(
                inputScanner,
                Constants.MIN_TASK_ID,
                Integer.MAX_VALUE
        );
        deleteRequestDto.setTaskId(targetId);

        return deleteRequestDto;
    }

    /**
     * Loops until user enters an integer within [minValue, maxValue].
     */
    private static int readIntInRange(Scanner inputScanner, int minValue, int maxValue) {
        int resultValue = 0;
        boolean isValid = false;
        String rawInput = "";

        // Repeat prompt until input parses cleanly inside range.
        while (!isValid) {
            rawInput = inputScanner.nextLine();

            // Parse and validate integer bounds, printing errors on failure.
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
     * Loops until user enters a non-blank text string.
     */
    private static String readNonEmptyText(Scanner inputScanner, String promptText) {
        String resultText = "";
        boolean isValid = false;
        String rawInput = "";

        // Repeat prompt until non-empty string is entered.
        while (!isValid) {
            System.out.println(promptText);
            rawInput = inputScanner.nextLine();

            // Validate non-empty text and print error when blank.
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
     * Loops until user enters a valid plan time in [8.0, 17.5] with step 0.5.
     */
    private static double readPlanTime(Scanner inputScanner, String promptText) {
        double resultTime = 0.0;
        boolean isValid = false;
        String rawInput = "";

        // Repeat prompt until valid task time is entered.
        while (!isValid) {
            System.out.println(promptText);
            rawInput = inputScanner.nextLine();

            // Validate range and 0.5-hour step, printing errors on failure.
            try {
                resultTime = Validation.parsePlanTime(rawInput);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return resultTime;
    }

    /**
     * Loops until user enters a strictly valid dd-MM-yyyy date.
     */
    private static LocalDate readStrictDate(Scanner inputScanner) {
        LocalDate resultDate = null;
        boolean isValid = false;
        String rawInput = "";

        // Repeat prompt until date parses strictly.
        while (!isValid) {
            System.out.println(Message.PROMPT_DATE);
            rawInput = inputScanner.nextLine();

            // Parse strict date and report format error when invalid.
            try {
                resultDate = Validation.parseStrictDate(rawInput);
                isValid = true;
            } catch (InvalidInputException | DateFormatException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return resultDate;
    }
}
