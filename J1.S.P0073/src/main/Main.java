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
     * Diem vao chinh chay vong lap menu chuong trinh Handy Expense.
     */
    public static void main(String [] argsArray) {
        ExpenseController expenseController = new ExpenseController();
        int menuChoice = 0;

        // Mo Scanner bang try-with-resources de dam bao giai phong tai nguyen.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Lap menu cho den khi nguoi dung chon thoat.
            while (menuChoice != Constants.MENU_QUIT) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD,
                        Constants.MENU_QUIT
                );

                // Dieu huong moi luong nghiep vu den controller dung mot lan.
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
     * Doc va kiem tra du lieu nguoi dung de tao RequestDTO them chi phi.
     */
    private static ExpenseRequestDTO readAddExpenseRequest(Scanner inputScanner) {
        ExpenseRequestDTO requestDto = new ExpenseRequestDTO();
        LocalDate expenseDate = null;
        double expenseAmount = 0.0;
        String expenseContent = "";

        // In tieu de chuc nang va doc cac truong da kiem tra hop le.
        System.out.println(Message.HEADER_ADD);
        expenseDate = Main.readStrictDate(inputScanner);
        expenseAmount = Main.readPositiveDouble(inputScanner, Message.PROMPT_AMOUNT);
        expenseContent = Main.readNonEmptyText(inputScanner, Message.PROMPT_CONTENT);

        // Dien du lieu vao DTO truoc khi tra ve cho ben goi.
        requestDto.setExpenseDate(expenseDate);
        requestDto.setAmount(expenseAmount);
        requestDto.setContent(expenseContent);

        return requestDto;
    }

    /**
     * Doc va kiem tra Id chi phi de tao RequestDTO xoa chi phi.
     */
    private static ExpenseRequestDTO readDeleteExpenseRequest(Scanner inputScanner) {
        ExpenseRequestDTO requestDto = new ExpenseRequestDTO();
        int targetId = 0;

        // In tieu de chuc nang va doc Id so nguyen duong.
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
     * Lap cho den khi nguoi dung nhap so nguyen trong [minValue, maxValue].
     */
    private static int readIntInRange(
            Scanner inputScanner,
            int minValue,
            int maxValue
    ) {
        int resultValue = 0;
        boolean isValid = false;
        String rawInput = "";

        // Nhap lai cho den khi gia tri nam trong pham vi cho phep.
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
     * Lap cho den khi nguoi dung nhap so thuc duong hop le.
     */
    private static double readPositiveDouble(
            Scanner inputScanner,
            String promptText
    ) {
        double resultValue = 0.0;
        boolean isValid = false;
        String rawInput = "";

        // Nhap lai cho den khi chuoi chuyen doi duoc thanh so duong.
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
     * Lap cho den khi nguoi dung nhap chuoi khong rong.
     */
    private static String readNonEmptyText(
            Scanner inputScanner,
            String promptText
    ) {
        String resultText = "";
        boolean isValid = false;
        String rawInput = "";

        // Nhap lai cho den khi nhan duoc chuoi khong rong.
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
     * Lap cho den khi nguoi dung nhap ngay hop le theo dinh dang dd-MM-yyyy.
     */
    private static LocalDate readStrictDate(Scanner inputScanner) {
        LocalDate resultDate = null;
        boolean isValid = false;
        String rawInput = "";

        // Nhap lai cho den khi phan tich ngay lich nghiem ngat thanh cong.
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
