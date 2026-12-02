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
     * Diem vao chuong trinh, dieu phoi menu, tao RequestDTO va goi controller.
     */
    public static void main(String [] argsArray) {
        DoctorController doctorController = new DoctorController();
        DoctorRequestDTO requestDto = null;
        int menuChoice = 0;

        // Mo Scanner bang try-with-resources de dong tai nguyen an toan.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Lap lai menu cho den khi nguoi dung chon Thoat.
            while (menuChoice != Constants.MENU_EXIT) {
                System.out.println(Message.MAIN_MENU);
                menuChoice = Main.readIntInRange(
                        inputScanner,
                        Constants.MENU_ADD_DOCTOR,
                        Constants.MENU_EXIT
                );

                // Dieu huong lua chon den dung mot loi goi controller moi luong.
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
     * Doc va kiem tra hop le cac truong can thiet de them bac si moi.
     */
    private static DoctorRequestDTO readAddDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO addRequestDto = new DoctorRequestDTO();
        String code = "";
        String name = "";
        String specialization = "";
        int availability = 0;

        // In tieu de chuc nang va doc cac truong chuoi bat buoc.
        System.out.println(Message.HEADER_ADD);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        name = Main.readNonEmptyText(inputScanner, Message.PROMPT_NAME);
        specialization = Main.readNonEmptyText(
                inputScanner,
                Message.PROMPT_SPECIALIZATION
        );

        // Doc so ca truc la so nguyen khong am.
        System.out.println(Message.PROMPT_AVAILABILITY);
        availability = Main.readIntInRange(
                inputScanner,
                Constants.MIN_AVAILABILITY,
                Integer.MAX_VALUE
        );

        // Gan cac gia tri da chuan hoa vao request DTO.
        addRequestDto.setCode(code);
        addRequestDto.setName(Validation.formatProperText(name));
        addRequestDto.setSpecialization(Validation.formatProperText(specialization));
        addRequestDto.setAvailability(Integer.valueOf(availability));

        return addRequestDto;
    }

    /**
     * Doc ma bac si va cac truong tuy chon de cap nhat thong tin bac si.
     */
    private static DoctorRequestDTO readUpdateDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO updateRequestDto = new DoctorRequestDTO();
        String code = "";
        String rawName = "";
        String rawSpecialization = "";
        Integer newAvailability = null;

        // In tieu de va doc ma bac si can cap nhat.
        System.out.println(Message.HEADER_UPDATE);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        updateRequestDto.setCode(code);

        // Doc ten tuy chon (de trong de giu gia tri cu).
        System.out.println(Message.PROMPT_UPDATE_NAME);
        rawName = inputScanner.nextLine().trim();

        // Chuan hoa va luu ten khi nguoi dung nhap gia tri moi.
        if (!rawName.isEmpty()) {
            updateRequestDto.setName(Validation.formatProperText(rawName));
        }

        // Doc chuyen khoa tuy chon (de trong de giu gia tri cu).
        System.out.println(Message.PROMPT_UPDATE_SPEC);
        rawSpecialization = inputScanner.nextLine().trim();

        // Chuan hoa va luu chuyen khoa khi nguoi dung nhap gia tri moi.
        if (!rawSpecialization.isEmpty()) {
            updateRequestDto.setSpecialization(
                    Validation.formatProperText(rawSpecialization)
            );
        }

        // Doc so ca truc tuy chon khong am.
        newAvailability = Main.readOptionalAvailability(inputScanner);
        updateRequestDto.setAvailability(newAvailability);

        return updateRequestDto;
    }

    /**
     * Doc ma bac si can xoa va dong goi vao RequestDTO.
     */
    private static DoctorRequestDTO readDeleteDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO deleteRequestDto = new DoctorRequestDTO();
        String code = "";

        // In tieu de va doc ma bac si bat buoc.
        System.out.println(Message.HEADER_DELETE);
        code = Main.readNonEmptyText(inputScanner, Message.PROMPT_CODE).toUpperCase();
        deleteRequestDto.setCode(code);

        return deleteRequestDto;
    }

    /**
     * Doc tu khoa tim kiem (cho phep rong de lay tat ca) vao RequestDTO.
     */
    private static DoctorRequestDTO readSearchDoctorRequestDto(Scanner inputScanner) {
        DoctorRequestDTO searchRequestDto = new DoctorRequestDTO();
        String keyword = "";

        // In tieu de va doc tu khoa, khong chan chuoi rong.
        System.out.println(Message.HEADER_SEARCH);
        System.out.println(Message.PROMPT_SEARCH_TEXT);
        keyword = inputScanner.nextLine().trim();
        searchRequestDto.setSearchText(keyword);

        return searchRequestDto;
    }

    /**
     * Lap lai cho den khi nguoi dung nhap chuoi khong rong.
     */
    private static String readNonEmptyText(Scanner inputScanner, String promptText) {
        String resultText = "";
        String rawInput = "";
        boolean isValid = false;

        // Lap lai yeu cau nhap cho den khi chuoi sau khi cat khoang trang khac rong.
        while (!isValid) {
            System.out.println(promptText);
            rawInput = inputScanner.nextLine();

            // Kiem tra chuoi khong rong va in loi neu nguoi dung bo trong.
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
     * Lap lai cho den khi nguoi dung nhap so nguyen trong khoang [minValue, maxValue].
     */
    private static int readIntInRange(Scanner inputScanner, int minValue, int maxValue) {
        int resultValue = 0;
        String rawInput = "";
        boolean isValid = false;

        // Lap lai cho den khi chuyen doi thanh cong va nam trong [minValue, maxValue].
        while (!isValid) {
            rawInput = inputScanner.nextLine();

            // Chuyen doi va kiem tra mien gia tri, in thong bao neu loi.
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
     * Lap lai cho den khi nguoi dung de trong (null) hoac nhap so nguyen >= 0.
     */
    private static Integer readOptionalAvailability(Scanner inputScanner) {
        Integer resultValue = null;
        String rawInput = "";
        boolean isValid = false;

        // Lap lai cho den khi bo trong hoac nhap so nguyen >= 0.
        while (!isValid) {
            System.out.println(Message.PROMPT_UPDATE_AVAIL);
            rawInput = inputScanner.nextLine();

            // Kiem tra so nguyen tuy chon va in loi cho den khi hop le.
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
