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
     * Diem vao chuong trinh dieu phoi menu va goi controller mot lan moi luong.
     */
    public static void main(String [] argsArray) {
        TaskController taskController = new TaskController();
        TaskRequestDTO requestDto = null;
        int menuChoice = 0;

        // Mo scanner bang try-with-resources de dam bao dong tai nguyen.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Chay vong lap menu cho den khi nguoi dung chon Thoat.
            while (menuChoice != Constants.MENU_EXIT) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD_TASK,
                        Constants.MENU_EXIT
                );

                // Dieu huong lua chon toi mot loi goi controller duy nhat.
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
     * Doc va kiem tra day du cac truong de tao TaskRequestDTO moi.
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

        // In tieu de muc them cong viec va doc ten yeu cau.
        System.out.println(Message.HEADER_ADD);
        requirementName = Main.readNonEmptyText(inputScanner, Message.PROMPT_NAME);
        newRequestDto.setRequirementName(Validation.formatProperName(requirementName));

        // Doc va anh xa ma so loai cong viec sang enum.
        System.out.println(Message.PROMPT_TYPE);
        typeId = Main.readIntInRange(
                inputScanner,
                Constants.MIN_TASK_TYPE_ID,
                Constants.MAX_TASK_TYPE_ID
        );
        newRequestDto.setTaskType(TaskType.fromTypeId(typeId));

        // Doc va kiem tra ngay hop le theo lich.
        taskDate = Main.readStrictDate(inputScanner);
        newRequestDto.setTaskDate(taskDate);

        // Doc gio bat dau va ket thuc cho den khi From < To.
        while (true) {
            planFrom = Main.readPlanTime(inputScanner, Message.PROMPT_FROM);
            planTo = Main.readPlanTime(inputScanner, Message.PROMPT_TO);

            // Thoat vong lap khi gio bat dau nho hon gio ket thuc.
            if (planFrom < planTo) {
                break;
            }

            System.out.println(Message.ERROR_TIME_ORDER);
        }

        newRequestDto.setPlanFrom(planFrom);
        newRequestDto.setPlanTo(planTo);

        // Doc ten nguoi phu trach va nguoi kiem duyet.
        assignee = Main.readNonEmptyText(inputScanner, Message.PROMPT_ASSIGNEE);
        reviewer = Main.readNonEmptyText(inputScanner, Message.PROMPT_REVIEWER);
        newRequestDto.setAssignee(Validation.formatProperName(assignee));
        newRequestDto.setReviewer(Validation.formatProperName(reviewer));

        return newRequestDto;
    }

    /**
     * Doc ma Id cong viec hop le va dong goi vao TaskRequestDTO de xoa.
     */
    private static TaskRequestDTO readDeleteRequestDto(Scanner inputScanner) {
        TaskRequestDTO deleteRequestDto = new TaskRequestDTO();
        int targetId = 0;

        // Yeu cau nhap ma Id cong viec va kiem tra mien gia tri.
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
     * Lap cho den khi nguoi dung nhap so nguyen trong doan [minValue, maxValue].
     */
    private static int readIntInRange(Scanner inputScanner, int minValue, int maxValue) {
        int resultValue = 0;
        boolean isValid = false;
        String rawInput = "";

        // Lap lai yeu cau nhap cho den khi so nguyen nam trong mien cho phep.
        while (!isValid) {
            rawInput = inputScanner.nextLine();

            // Phan tich va kiem tra mien so nguyen, in loi neu khong hop le.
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
     * Lap cho den khi nguoi dung nhap chuoi khong rong.
     */
    private static String readNonEmptyText(Scanner inputScanner, String promptText) {
        String resultText = "";
        boolean isValid = false;
        String rawInput = "";

        // Lap lai yeu cau nhap cho den khi chuoi khong bi trong.
        while (!isValid) {
            System.out.println(promptText);
            rawInput = inputScanner.nextLine();

            // Kiem tra chuoi khong rong va in loi neu bo trong.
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
     * Lap cho den khi nguoi dung nhap gio hop le trong [8.0, 17.5] buoc 0.5.
     */
    private static double readPlanTime(Scanner inputScanner, String promptText) {
        double resultTime = 0.0;
        boolean isValid = false;
        String rawInput = "";

        // Lap lai yeu cau nhap cho den khi gio cong viec hop le.
        while (!isValid) {
            System.out.println(promptText);
            rawInput = inputScanner.nextLine();

            // Kiem tra mien gia tri va buoc nhay 0.5 gio, in loi neu sai.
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
     * Lap cho den khi nguoi dung nhap ngay dd-MM-yyyy hop le theo lich.
     */
    private static LocalDate readStrictDate(Scanner inputScanner) {
        LocalDate resultDate = null;
        boolean isValid = false;
        String rawInput = "";

        // Lap lai yeu cau nhap cho den khi ngay phan tich thanh cong.
        while (!isValid) {
            System.out.println(Message.PROMPT_DATE);
            rawInput = inputScanner.nextLine();

            // Phan tich ngay nghiem ngat va bao loi dinh dang neu sai.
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
