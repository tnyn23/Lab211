package main;

import constants.Constants;
import constants.Message;
import controller.ExpenseController;
import dto.ExpenseRequestDTO;
import exception.DateFormatException;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.time.LocalDate;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Entry point running the Handy Expense menu loop.
     */
    public static void main(String [] argsArray) {
        ExpenseController expenseController = new ExpenseController();
        int menuChoice = 0;

        // Open Scanner with try-with-resources to guarantee cleanup.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Repeat menu loop until user selects Quit.
            while (menuChoice != Constants.MENU_QUIT) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD,
                        Constants.MENU_QUIT
                );

                // Dispatch each workflow to controller exactly once.
                switch (menuChoice) {
                    case Constants.MENU_ADD:
                        ExpenseRequestDTO addRequestDto =
                                Main.readAddExpenseRequest(inputScanner);
                        expenseController.handleAddExpense(addRequestDto);
                        break;
                    case Constants.MENU_DISPLAY:
                        expenseController.handleDisplayExpenses();
                        break;
                    case Constants.MENU_DELETE:
                        ExpenseRequestDTO deleteRequestDto =
                                Main.readDeleteExpenseRequest(inputScanner);
                        expenseController.handleDeleteExpense(deleteRequestDto);
                        break;
                    case Constants.MENU_QUIT:
                        break;
                    default:
                        break;
                }
            }
        }
    }

    /**
     * Reads and validates user inputs to construct an add-expense request DTO.
     */
    private static ExpenseRequestDTO readAddExpenseRequest(Scanner inputScanner) {
        ExpenseRequestDTO requestDto = new ExpenseRequestDTO();
        LocalDate expenseDate = null;
        double expenseAmount = 0.0;
        String expenseContent = "";

        // Print section header and read validated fields.
        System.out.println(Message.HEADER_ADD);
        expenseDate = Main.readStrictDate(inputScanner);
        expenseAmount = Main.readPositiveDouble(inputScanner, Message.PROMPT_AMOUNT);
        expenseContent = Main.readNonEmptyText(inputScanner, Message.PROMPT_CONTENT);

        // Populate DTO before returning to caller.
        requestDto.setExpenseDate(expenseDate);
        requestDto.setAmount(expenseAmount);
        requestDto.setContent(expenseContent);

        return requestDto;
    }

    /**
     * Reads and validates an expense Id to construct a delete-expense request DTO.
     */
    private static ExpenseRequestDTO readDeleteExpenseRequest(Scanner inputScanner) {
        ExpenseRequestDTO requestDto = new ExpenseRequestDTO();
        int targetId = 0;

        // Print section header and read positive integer Id.
        System.out.println(Message.HEADER_DELETE);
        System.out.println(Message.PROMPT_DELETE_ID);
        targetId = Main.readIntInRange(
                inputScanner,
                Constants.MIN_EXPENSE_ID,
                Integer.MAX_VALUE
        );
        requestDto.setExpenseId(targetId);

        return requestDto;
    }

    /**
     * Loops until user enters an integer within [minValue, maxValue].
     */
    private static int readIntInRange(
            Scanner inputScanner,
            int minValue,
            int maxValue
    ) {
        int resultValue = 0;
        boolean isValid = false;
        String rawInput = "";

        // Retry reading until input parses within allowed bounds.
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
     * Loops until user enters a positive double value.
     */
    private static double readPositiveDouble(
            Scanner inputScanner,
            String promptText
    ) {
        double resultValue = 0.0;
        boolean isValid = false;
        String rawInput = "";

        // Retry reading until input parses as a positive number.
        while (!isValid) {
            System.out.println(promptText);
            rawInput = inputScanner.nextLine();

            try {
                resultValue = Validation.parsePositiveDouble(rawInput);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return resultValue;
    }

    /**
     * Loops until user enters a non-empty text value.
     */
    private static String readNonEmptyText(
            Scanner inputScanner,
            String promptText
    ) {
        String resultText = "";
        boolean isValid = false;
        String rawInput = "";

        // Retry reading until a non-blank string is entered.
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
     * Loops until user enters a strictly valid dd-MM-yyyy date.
     */
    private static LocalDate readStrictDate(Scanner inputScanner) {
        LocalDate resultDate = null;
        boolean isValid = false;
        String rawInput = "";

        // Retry reading until strict calendar date parsing succeeds.
        while (!isValid) {
            System.out.println(Message.PROMPT_DATE);
            rawInput = inputScanner.nextLine();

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
