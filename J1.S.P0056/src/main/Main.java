package main;

import constants.Constants;
import constants.Message;
import constants.SalaryStatus;
import controller.WorkerController;
import dto.WorkerRequestDTO;
import java.util.Scanner;
import utils.Validation;

public class Main {

    // Diem khoi chay chuong trinh va dieu khien menu chinh
    public static void main(String [] argsArray) {
        WorkerController controller = new WorkerController();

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
                    WorkerRequestDTO dto = new WorkerRequestDTO();

                    // Xu ly chuc nang theo lua chon menu
                    switch (choice) {
                        case Constants.MENU_ADD:
                            // Nhap Code va check trung ngay truoc khi nhap tiep
                            System.out.println(Message.TITLE_ADD_WORKER);
                            System.out.print(Message.ENTER_CODE);
                            dto.setId(Validation.getString(sc.nextLine()));
                            controller.checkDuplicate(dto.getId());
                            System.out.print(Message.ENTER_NAME);
                            dto.setName(Validation.getString(sc.nextLine()));
                            System.out.print(Message.ENTER_AGE);
                            dto.setAge(Validation.getInt(
                                    sc.nextLine(),
                                    Constants.MIN_AGE,
                                    Constants.MAX_AGE
                            ));
                            System.out.print(Message.ENTER_SALARY);
                            dto.setSalary(Validation.getPositiveDouble(sc.nextLine()));
                            System.out.print(Message.ENTER_LOCATION);
                            dto.setLocation(Validation.getString(sc.nextLine()));
                            controller.addWorker(dto);
                            break;

                        case Constants.MENU_UP_SALARY:
                        case Constants.MENU_DOWN_SALARY:
                            // Check kho rong va Id ton tai ngay truoc khi nhap Salary
                            controller.checkEmpty();
                            System.out.println(Message.TITLE_SALARY);
                            System.out.print(Message.ENTER_CODE);
                            dto.setId(Validation.getString(sc.nextLine()));
                            controller.checkExists(dto.getId());
                            System.out.print(Message.ENTER_SALARY);
                            dto.setSalary(Validation.getPositiveDouble(sc.nextLine()));

                            // Gan trang thai UP hoac DOWN tuong ung voi menu
                            if (choice == Constants.MENU_UP_SALARY) {
                                dto.setStatus(SalaryStatus.UP);
                            } else {
                                // Gan trang thai DOWN khi chon giam luong
                                dto.setStatus(SalaryStatus.DOWN);
                            }

                            controller.adjustSalary(dto);
                            break;

                        case Constants.MENU_DISPLAY:
                            // Check kho rong truoc khi hien thi bang lich su
                            controller.checkEmpty();
                            System.out.println(Message.TITLE_DISPLAY);
                            controller.displaySalaryHistory();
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
