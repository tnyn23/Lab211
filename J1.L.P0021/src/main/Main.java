package main;

import constants.Constants;
import constants.Message;
import controller.StudentController;
import dto.StudentRequestDTO;
import java.util.Scanner;
import utils.Validation;

public class Main {

    // Diem khoi chay chuong trinh va dieu khien menu Student Management
    public static void main(String [] argsArray) {
        StudentController controller = new StudentController();

        // Mo Scanner bang try-with-resources de tu dong dong an toan
        try (Scanner sc = new Scanner(System.in)) {

            // Lap menu chinh cho den khi nguoi dung chon Exit
            while (true) {
                System.out.println(Message.MENU);
                System.out.print(Message.ENTER_CHOICE);

                // Bat va in thong bao ngoai le tu Validation hoac Service
                try {
                    int choice = Validation.getInt(
                            sc.nextLine(),
                            Constants.MENU_CREATE,
                            Constants.MENU_EXIT
                    );
                    StudentRequestDTO dto = null;
                    boolean shouldAsk = false;
                    String confirm = "";
                    String action = "";

                    // Dieu huong chuc nang theo lua chon menu
                    switch (choice) {
                        case Constants.MENU_CREATE:
                            // Lap nhap sinh vien cho den khi du so luong va chon N
                            while (true) {
                                dto = new StudentRequestDTO();
                                System.out.print(Message.ENTER_ID);
                                dto.setId(Validation.getString(sc.nextLine()));
                                System.out.print(Message.ENTER_NAME);
                                dto.setName(Validation.getString(sc.nextLine()));
                                System.out.print(Message.ENTER_SEMESTER);
                                dto.setSemester(Validation.getString(sc.nextLine()));
                                System.out.print(Message.ENTER_COURSE);
                                dto.setCourse(Validation.getCourse(sc.nextLine()));
                                shouldAsk = controller.createStudent(dto);

                                // Khi dat moc so luong sinh vien thi hoi tiep tuc Y/N
                                if (shouldAsk) {
                                    System.out.print(Message.ASK_CONTINUE);
                                    confirm = Validation.getTwoOption(
                                            sc.nextLine(),
                                            Constants.OPTION_YES,
                                            Constants.OPTION_NO,
                                            Message.INVALID_YN
                                    );

                                    // Quay ve menu chinh khi nguoi dung chon N
                                    if (Constants.OPTION_NO.equals(confirm)) {
                                        break;
                                    }
                                }
                            }
                            break;

                        case Constants.MENU_FIND_SORT:
                            // Nhap tu khoa ten va goi controller tim kiem sap xep 1 lan
                            dto = new StudentRequestDTO();
                            System.out.print(Message.ENTER_SEARCH_NAME);
                            dto.setKeyword(Validation.getString(sc.nextLine()));
                            controller.findAndSort(dto);
                            break;

                        case Constants.MENU_UPDATE_DELETE:
                            // Nhap Id va lua chon U (cap nhat) hoac D (xoa)
                            dto = new StudentRequestDTO();
                            System.out.print(Message.ENTER_ID);
                            dto.setId(Validation.getString(sc.nextLine()));
                            System.out.print(Message.ASK_UPDATE_DELETE);
                            action = Validation.getTwoOption(
                                    sc.nextLine(),
                                    Constants.ACTION_UPDATE,
                                    Constants.ACTION_DELETE,
                                    Message.INVALID_UD
                            );

                            // Goi rieng tung workflow update hoac delete trong Controller
                            if (Constants.ACTION_UPDATE.equals(action)) {
                                System.out.print(Message.ENTER_NAME);
                                dto.setName(Validation.getString(sc.nextLine()));
                                System.out.print(Message.ENTER_SEMESTER);
                                dto.setSemester(Validation.getString(sc.nextLine()));
                                System.out.print(Message.ENTER_COURSE);
                                dto.setCourse(Validation.getCourse(sc.nextLine()));
                                controller.updateStudent(dto);
                            } else {
                                // Thuc hien xoa sinh vien theo Id da nhap
                                controller.deleteStudent(dto);
                            }
                            break;

                        case Constants.MENU_REPORT:
                            // Goi controller hien thi bang bao cao tong hop 1 lan
                            controller.report();
                            break;

                        case Constants.MENU_EXIT:
                            // Thoat chuong trinh
                            return;

                        default:
                            break;
                    }
                } catch (Exception e) {
                    // Hien thi thong bao loi ra man hinh
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}
