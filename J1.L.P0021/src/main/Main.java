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
     * Diem vao chuong trinh khoi chay ung dung quan ly sinh vien console.
     */
    public static void main(String [] argsArray) {
        Main application = new Main();

        // Chay luong tren doi tuong instance de khong dung trang thai static.
        application.run();
    }

    /**
     * Chay vong lap menu chinh va dieu huong moi luong sang StudentController.
     */
    private void run() {
        StudentController studentController = new StudentController();
        boolean isRunning = true;
        int selectedChoice = 0;

        // Quan ly vong doi Scanner console bang try-with-resources.
        try (Scanner inputScanner = new Scanner(System.in)) {
            while (isRunning) {
                System.out.println(Message.MAIN_MENU);
                selectedChoice = readMenuChoice(inputScanner);

                // Dieu huong lua chon sang luong xu ly goi controller mot lan.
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
     * Yeu cau nhap cho den khi chon muc menu hop le tu 1 den 5.
     */
    private int readMenuChoice(Scanner inputScanner) {
        String rawInput = "";
        int parsedChoice = 0;
        boolean isValid = false;

        // Lap cho den khi so nguyen nhap vao nam trong mien menu hop le.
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
     * Thu thap thong tin sinh vien va goi handleCreateStudent mot lan moi ban ghi.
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

        // Cho phep tao mot hoac nhieu ban ghi dang ky sinh vien lien tiep.
        while (isCreating) {
            System.out.println(Message.HEADER_CREATE);
            studentId = readValidStudentId(inputScanner);
            studentName = readValidStudentName(inputScanner, Message.PROMPT_STUDENT_NAME);
            semester = readValidSemester(inputScanner, Message.PROMPT_SEMESTER);
            selectedCourse = readValidCourse(inputScanner, Message.PROMPT_COURSE);

            // Dong goi RequestDTO va goi controller mot lan cho lan tao nay.
            requestDTO = new StudentRequestDTO(
                    studentId,
                    studentName,
                    semester,
                    selectedCourse);
            studentController.handleCreateStudent(requestDTO);

            // Hoi nguoi dung co muon tiep tuc them ban ghi sinh vien khac khong.
            continueChoice = readYesNoChoice(inputScanner);
            if (continueChoice.equals(Constants.CHOICE_NO)) {
                isCreating = false;
            }
        }
    }

    /**
     * Thu thap tu khoa ten tuy chon va goi handleFindAndSort mot lan.
     */
    private void processFindAndSortWorkflow(
            Scanner inputScanner,
            StudentController studentController) {
        String searchKeyword = "";
        StudentRequestDTO requestDTO = null;

        // Doc tu khoa tim kiem mot phan ten sinh vien (co the bo trong).
        System.out.println(Message.HEADER_FIND_SORT);
        System.out.print(Message.PROMPT_SEARCH_NAME);
        searchKeyword = inputScanner.nextLine();

        // Dong goi RequestDTO va goi controller dung mot lan.
        requestDTO = new StudentRequestDTO(searchKeyword);
        studentController.handleFindAndSort(requestDTO);
    }

    /**
     * Thu thap du lieu cap nhat hoac xoa va goi handleUpdateOrDelete mot lan.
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

        // Thu thap ma sinh vien, loai thao tac va khoa dang ky tuy chon.
        System.out.println(Message.HEADER_UPDATE_DELETE);
        studentId = readValidStudentId(inputScanner);
        actionType = readActionChoice(inputScanner);
        targetSemester = readOptionalSemester(inputScanner);
        targetCourse = readOptionalCourse(inputScanner);

        // Tao RequestDTO cap nhat hoac xoa tuy theo thao tac da chon.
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

        // Goi controller dung mot lan cho luong cap nhat hoac xoa.
        studentController.handleUpdateOrDelete(requestDTO);
    }

    /**
     * Yeu cau nhap cho den khi ma sinh vien hop le.
     */
    private String readValidStudentId(Scanner inputScanner) {
        String rawInput = "";
        String validId = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi ma sinh vien dat kiem tra dinh dang.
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
     * Yeu cau nhap cho den khi ho ten sinh vien hop le.
     */
    private String readValidStudentName(Scanner inputScanner, String promptText) {
        String rawInput = "";
        String validName = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi ten sinh vien dat kiem tra dinh dang.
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
     * Yeu cau nhap cho den khi chuoi hoc ky hop le.
     */
    private String readValidSemester(Scanner inputScanner, String promptText) {
        String rawInput = "";
        String validSemester = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi hoc ky dat kiem tra dinh dang.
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
     * Yeu cau nhap hoc ky tuy chon hop le hoac bo trong.
     */
    private String readOptionalSemester(Scanner inputScanner) {
        String rawInput = "";
        String validSemester = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi de trong hoac nhap hoc ky hop le.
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
     * Yeu cau nhap cho den khi lua chon khoa hoc (1-3) hop le.
     */
    private CourseName readValidCourse(Scanner inputScanner, String promptText) {
        String rawInput = "";
        CourseName selectedCourse = null;
        boolean isValid = false;

        // Lap lai yeu cau cho den khi chon duoc enum CourseName hop le.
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
     * Yeu cau nhap lua chon khoa hoc tuy chon (1-3) hoac bo trong.
     */
    private CourseName readOptionalCourse(Scanner inputScanner) {
        String rawInput = "";
        CourseName selectedCourse = null;
        boolean isValid = false;

        // Lap lai yeu cau cho den khi de trong hoac chon khoa hoc hop le.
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
     * Yeu cau nhap cho den khi nguoi dung chon U (Cap nhat) hoac D (Xoa).
     */
    private String readActionChoice(Scanner inputScanner) {
        String rawInput = "";
        String validAction = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi nhap dung U hoac D.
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
     * Yeu cau nhap cho den khi nguoi dung chon Y (Co) hoac N (Khong).
     */
    private String readYesNoChoice(Scanner inputScanner) {
        String rawInput = "";
        String validChoice = "";
        boolean isValid = false;

        // Lap lai yeu cau cho den khi nhap dung Y hoac N.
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
