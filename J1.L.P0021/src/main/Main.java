package main;

import constants.Constants;
import constants.CourseName;
import constants.Message;
import controller.StudentController;
import dto.StudentRequestDTO;
import dto.StudentUpdateRequestDTO;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Application entry point launching the Student Management console app.
     */
    public static void main(String [] argsArray) {
        Main application = new Main();

        // Start instance workflow without relying on static state.
        application.run();
    }

    /**
     * Runs the main menu loop and routes each workflow to StudentController.
     */
    private void run() {
        StudentController studentController = new StudentController();
        boolean isRunning = true;
        int selectedChoice = 0;

        // Manage console Scanner lifecycle with try-with-resources.
        try (Scanner inputScanner = new Scanner(System.in)) {
            while (isRunning) {
                System.out.println(Message.MAIN_MENU);
                selectedChoice = readMenuChoice(inputScanner);

                // Route user option to its dedicated single-call workflow.
                switch (selectedChoice) {
                    case Constants.MENU_CREATE:
                        processCreateWorkflow(inputScanner, studentController);
                        break;
                    case Constants.MENU_FIND_AND_SORT:
                        processFindAndSortWorkflow(inputScanner, studentController);
                        break;
                    case Constants.MENU_UPDATE_OR_DELETE:
                        processUpdateOrDeleteWorkflow(inputScanner, studentController);
                        break;
                    case Constants.MENU_REPORT:
                        studentController.handleReport();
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
     * Prompts until the user enters a valid menu choice between 1 and 5.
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
                        Constants.MENU_CREATE,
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
     * Collects student enrollment details and calls handleCreateStudent once per record.
     */
    private void processCreateWorkflow(
            Scanner inputScanner,
            StudentController studentController) {
        String studentId = "";
        String studentName = "";
        String semester = "";
        CourseName selectedCourse = null;
        StudentRequestDTO requestDTO = null;
        String continueChoice = "";
        boolean isCreating = true;

        // Allow creating one or more student enrollments interactively.
        while (isCreating) {
            System.out.println(Message.HEADER_CREATE);
            studentId = readValidStudentId(inputScanner);
            studentName = readValidStudentName(inputScanner, Message.PROMPT_STUDENT_NAME);
            semester = readValidSemester(inputScanner, Message.PROMPT_SEMESTER);
            selectedCourse = readValidCourse(inputScanner, Message.PROMPT_COURSE);

            // Pack RequestDTO and invoke controller once for this creation.
            requestDTO = new StudentRequestDTO(
                    studentId,
                    studentName,
                    semester,
                    selectedCourse);
            studentController.handleCreateStudent(requestDTO);

            // Prompt user whether to continue adding another student record.
            continueChoice = readYesNoChoice(inputScanner);
            if (continueChoice.equals(Constants.CHOICE_NO)) {
                isCreating = false;
            }
        }
    }

    /**
     * Collects optional name filter and calls handleFindAndSort once.
     */
    private void processFindAndSortWorkflow(
            Scanner inputScanner,
            StudentController studentController) {
        String searchKeyword = "";
        StudentRequestDTO requestDTO = null;

        // Read optional partial student name keyword.
        System.out.println(Message.HEADER_FIND_SORT);
        System.out.print(Message.PROMPT_SEARCH_NAME);
        searchKeyword = inputScanner.nextLine();

        // Pack RequestDTO and invoke controller exactly once.
        requestDTO = new StudentRequestDTO(searchKeyword);
        studentController.handleFindAndSort(requestDTO);
    }

    /**
     * Collects update or delete inputs and calls handleUpdateOrDelete once.
     */
    private void processUpdateOrDeleteWorkflow(
            Scanner inputScanner,
            StudentController studentController) {
        String studentId = "";
        String actionType = "";
        String targetSemester = "";
        CourseName targetCourse = null;
        String newStudentName = "";
        String newSemester = "";
        CourseName newCourse = null;
        StudentUpdateRequestDTO requestDTO = null;

        // Collect target identifier, action type, and optional enrollment key.
        System.out.println(Message.HEADER_UPDATE_DELETE);
        studentId = readValidStudentId(inputScanner);
        actionType = readActionChoice(inputScanner);
        targetSemester = readOptionalSemester(inputScanner);
        targetCourse = readOptionalCourse(inputScanner);

        // Build Update or Delete RequestDTO depending on selected action.
        if (actionType.equals(Constants.ACTION_UPDATE)) {
            newStudentName = readValidStudentName(inputScanner, Message.PROMPT_NEW_NAME);
            newSemester = readValidSemester(inputScanner, Message.PROMPT_NEW_SEMESTER);
            newCourse = readValidCourse(inputScanner, Message.PROMPT_NEW_COURSE);
            requestDTO = new StudentUpdateRequestDTO(
                    studentId,
                    targetSemester,
                    targetCourse,
                    Constants.ACTION_UPDATE,
                    newStudentName,
                    newSemester,
                    newCourse);
        } else {
            requestDTO = new StudentUpdateRequestDTO(
                    studentId,
                    targetSemester,
                    targetCourse);
        }

        // Invoke controller exactly once for the update/delete workflow.
        studentController.handleUpdateOrDelete(requestDTO);
    }

    /**
     * Prompts until a valid student Id is entered.
     */
    private String readValidStudentId(Scanner inputScanner) {
        String rawInput = "";
        String validId = "";
        boolean isValid = false;

        // Repeat prompt until student Id passes format validation.
        while (!isValid) {
            System.out.print(Message.PROMPT_STUDENT_ID);
            rawInput = inputScanner.nextLine();

            try {
                validId = Validation.validateStudentId(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validId;
    }

    /**
     * Prompts until a valid student full name is entered.
     */
    private String readValidStudentName(Scanner inputScanner, String promptText) {
        String rawInput = "";
        String validName = "";
        boolean isValid = false;

        // Repeat prompt until student name passes format validation.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                validName = Validation.validateStudentName(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validName;
    }

    /**
     * Prompts until a valid semester string is entered.
     */
    private String readValidSemester(Scanner inputScanner, String promptText) {
        String rawInput = "";
        String validSemester = "";
        boolean isValid = false;

        // Repeat prompt until semester passes format validation.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                validSemester = Validation.validateSemester(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validSemester;
    }

    /**
     * Prompts until a valid optional semester (or blank) is entered.
     */
    private String readOptionalSemester(Scanner inputScanner) {
        String rawInput = "";
        String validSemester = "";
        boolean isValid = false;

        // Repeat prompt until blank or valid semester is entered.
        while (!isValid) {
            System.out.print(Message.PROMPT_TARGET_SEMESTER);
            rawInput = inputScanner.nextLine();

            try {
                validSemester = Validation.validateOptionalSemester(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validSemester;
    }

    /**
     * Prompts until a valid course choice (1-3) is entered.
     */
    private CourseName readValidCourse(Scanner inputScanner, String promptText) {
        String rawInput = "";
        CourseName selectedCourse = null;
        boolean isValid = false;

        // Repeat prompt until a valid CourseName enum choice is entered.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                selectedCourse = Validation.validateCourseChoice(rawInput);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return selectedCourse;
    }

    /**
     * Prompts until a valid optional course choice (1-3 or blank) is entered.
     */
    private CourseName readOptionalCourse(Scanner inputScanner) {
        String rawInput = "";
        CourseName selectedCourse = null;
        boolean isValid = false;

        // Repeat prompt until blank or valid course choice is entered.
        while (!isValid) {
            System.out.print(Message.PROMPT_TARGET_COURSE);
            rawInput = inputScanner.nextLine();

            try {
                selectedCourse = Validation.validateOptionalCourseChoice(rawInput);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return selectedCourse;
    }

    /**
     * Prompts until the user enters U (Update) or D (Delete).
     */
    private String readActionChoice(Scanner inputScanner) {
        String rawInput = "";
        String validAction = "";
        boolean isValid = false;

        // Repeat prompt until U or D is entered.
        while (!isValid) {
            System.out.print(Message.PROMPT_ACTION);
            rawInput = inputScanner.nextLine();

            try {
                validAction = Validation.validateActionChoice(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validAction;
    }

    /**
     * Prompts until the user enters Y (Yes) or N (No).
     */
    private String readYesNoChoice(Scanner inputScanner) {
        String rawInput = "";
        String validChoice = "";
        boolean isValid = false;

        // Repeat prompt until Y or N is entered.
        while (!isValid) {
            System.out.print(Message.PROMPT_CONTINUE);
            rawInput = inputScanner.nextLine();

            try {
                validChoice = Validation.validateYesNoChoice(rawInput);
                isValid = true;
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return validChoice;
    }
}
