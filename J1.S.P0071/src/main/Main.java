package main;

import constants.Constants;
import constants.Message;
import constants.TaskType;
import controller.TaskController;
import dto.TaskRequestDTO;
import java.util.Scanner;
import utils.Validation;

public class Main {

    // Diem khoi chay chuong trinh va dieu khien menu Task Management
    public static void main(String [] argsArray) {
        TaskController controller = new TaskController();

        // Mo Scanner bang try-with-resources de tu dong dong an toan
        try (Scanner sc = new Scanner(System.in)) {

            // Lap menu cho den khi nguoi dung chon Exit
            while (true) {
                System.out.println(Message.MENU);
                System.out.print(Message.ENTER_CHOICE);

                // Bat va in thong bao ngoai le tu Validation hoac Service
                try {
                    int choice = Validation.getInt(
                            sc.nextLine(),
                            Constants.MENU_ADD,
                            Constants.MENU_EXIT
                    );
                    TaskRequestDTO dto = new TaskRequestDTO();
                    int typeId = 0;

                    // Xu ly chuc nang tuong ung voi lua chon menu
                    switch (choice) {
                        case Constants.MENU_ADD:
                            // Nhap day du thong tin cong viec moi
                            System.out.println(Message.TITLE_ADD);
                            System.out.print(Message.ENTER_NAME);
                            dto.setRequirementName(Validation.getString(sc.nextLine()));
                            System.out.print(Message.ENTER_TYPE);
                            typeId = Validation.getInt(
                                    sc.nextLine(),
                                    Constants.MIN_TYPE_ID,
                                    Constants.MAX_TYPE_ID
                            );
                            dto.setTaskType(TaskType.fromId(typeId));
                            System.out.print(Message.ENTER_DATE);
                            dto.setDate(Validation.getStrictDate(sc.nextLine()));
                            System.out.print(Message.ENTER_FROM);
                            dto.setPlanFrom(Validation.getPlanTime(sc.nextLine()));
                            System.out.print(Message.ENTER_TO);
                            dto.setPlanTo(Validation.getPlanTime(sc.nextLine()));
                            System.out.print(Message.ENTER_ASSIGNEE);
                            dto.setAssignee(Validation.getString(sc.nextLine()));
                            System.out.print(Message.ENTER_REVIEWER);
                            dto.setReviewer(Validation.getString(sc.nextLine()));
                            controller.addTask(dto);
                            break;

                        case Constants.MENU_DELETE:
                            // Nhap ma Id can xoa va goi controller xu ly
                            System.out.println(Message.TITLE_DELETE);
                            System.out.print(Message.ENTER_ID);
                            dto.setId(Validation.getInt(
                                    sc.nextLine(),
                                    Constants.MIN_ID,
                                    Integer.MAX_VALUE
                            ));
                            controller.deleteTask(dto);
                            break;

                        case Constants.MENU_DISPLAY:
                            // Hien thi bang danh sach cong viec
                            System.out.println(Message.TITLE_DISPLAY);
                            controller.displayTasks();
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
