package main;

import constants.Constants;
import constants.Message;
import controller.WorkerController;
import dto.SalaryAdjustRequestDTO;
import dto.WorkerRequestDTO;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Diem vao chinh chay vong lap menu chuong trinh Worker Management.
     */
    public static void main(String [] argsArray) {
        WorkerController workerController = new WorkerController();
        int menuChoice = 0;

        // Mo Scanner bang try-with-resources de dam bao giai phong tai nguyen.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Lap menu cho den khi nguoi dung chon thoat.
            while (menuChoice != Constants.MENU_EXIT) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD_WORKER,
                        Constants.MENU_EXIT
                );

                // Dieu huong moi luong nghiep vu den controller dung mot lan.
                switch (menuChoice) {
                    case Constants.MENU_ADD_WORKER:
                        WorkerRequestDTO addWorkerDto =
                                Main.readAddWorkerRequest(inputScanner);
                        workerController.handleAddWorker(addWorkerDto);
                        break;
                    case Constants.MENU_UP_SALARY:
                        SalaryAdjustRequestDTO upSalaryDto =
                                Main.readSalaryAdjustRequest(
                                        inputScanner,
                                        Message.HEADER_UP_SALARY
                                );
                        workerController.handleIncreaseSalary(upSalaryDto);
                        break;
                    case Constants.MENU_DOWN_SALARY:
                        SalaryAdjustRequestDTO downSalaryDto =
                                Main.readSalaryAdjustRequest(
                                        inputScanner,
                                        Message.HEADER_DOWN_SALARY
                                );
                        workerController.handleDecreaseSalary(downSalaryDto);
                        break;
                    case Constants.MENU_DISPLAY_HISTORY:
                        workerController.handleDisplaySalaryHistory();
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
     * Doc va kiem tra du lieu dau vao de tao RequestDTO them cong nhan.
     */
    private static WorkerRequestDTO readAddWorkerRequest(Scanner inputScanner) {
        WorkerRequestDTO requestDto = new WorkerRequestDTO();
        String workerId = "";
        String workerName = "";
        int workerAge = 0;
        double workerSalary = 0.0;
        String workLocation = "";

        // In tieu de chuc nang va doc cac thuoc tinh cong nhan da kiem tra.
        System.out.println(Message.HEADER_ADD);
        workerId = Main.readNonEmptyText(inputScanner, Message.PROMPT_ID);
        workerName = Main.readNonEmptyText(inputScanner, Message.PROMPT_NAME);
        workerAge = Main.readAgeInRange(inputScanner);
        workerSalary = Main.readPositiveDouble(inputScanner, Message.PROMPT_SALARY);
        workLocation = Main.readNonEmptyText(inputScanner, Message.PROMPT_LOCATION);

        // Dien du lieu vao DTO truoc khi tra ve cho ben goi.
        requestDto.setWorkerId(workerId);
        requestDto.setWorkerName(workerName);
        requestDto.setAge(workerAge);
        requestDto.setSalary(workerSalary);
        requestDto.setWorkLocation(workLocation);

        return requestDto;
    }

    /**
     * Doc va kiem tra du lieu dau vao de tao RequestDTO dieu chinh luong.
     */
    private static SalaryAdjustRequestDTO readSalaryAdjustRequest(
            Scanner inputScanner,
            String sectionHeader
    ) {
        SalaryAdjustRequestDTO requestDto = new SalaryAdjustRequestDTO();
        String workerId = "";
        double adjustAmount = 0.0;

        // In tieu de chuc nang va doc Id muc tieu cung so tien dieu chinh.
        System.out.println(sectionHeader);
        workerId = Main.readNonEmptyText(inputScanner, Message.PROMPT_ID);
        adjustAmount = Main.readPositiveDouble(
                inputScanner,
                Message.PROMPT_ADJUST_AMOUNT
        );

        // Dien du lieu vao DTO truoc khi tra ve cho ben goi.
        requestDto.setWorkerId(workerId);
        requestDto.setAdjustAmount(adjustAmount);

        return requestDto;
    }

    /**
     * Lap cho den khi nguoi dung nhap tuoi cong nhan hop le trong [18, 50].
     */
    private static int readAgeInRange(Scanner inputScanner) {
        int resultAge = 0;
        boolean isValid = false;
        String rawInput = "";

        // Lap yeu cau nhap cho den khi tuoi nam trong [MIN_AGE, MAX_AGE].
        while (!isValid) {
            System.out.println(Message.PROMPT_AGE);
            rawInput = inputScanner.nextLine();

            try {
                resultAge = Validation.parseIntInRange(
                        rawInput,
                        Constants.MIN_AGE,
                        Constants.MAX_AGE
                );
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return resultAge;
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
}
