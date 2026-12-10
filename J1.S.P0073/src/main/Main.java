package main;

import constants.Constants;
import constants.Message;
import controller.ExpenseController;
import dto.ExpenseRequestDTO;
import java.util.Scanner;
import utils.Validation;

public class Main {

    // Diem khoi chay chuong trinh va dieu khien menu Handy Expense
    public static void main(String [] argsArray) {
        ExpenseController controller = new ExpenseController();

        // Mo Scanner bang try-with-resources de tu dong dong an toan
        try (Scanner sc = new Scanner(System.in)) {

            // Lap menu cho den khi nguoi dung chon Quit
            while (true) {
                System.out.println(Message.MENU);
                System.out.print(Message.ENTER_CHOICE);

                // Bat va in thong bao ngoai le tu Validation hoac Service
                try {
                    int choice = Validation.getInt(
                            sc.nextLine(),
                            Constants.MENU_ADD,
                            Constants.MENU_QUIT
                    );
                    ExpenseRequestDTO dto = new ExpenseRequestDTO();

                    // Xu ly chuc nang tuong ung voi lua chon menu
                    switch (choice) {
                        case Constants.MENU_ADD:
                            // Nhap ngay, so tien va noi dung khoan chi phi moi
                            System.out.println(Message.TITLE_ADD);
                            System.out.print(Message.ENTER_DATE);
                            dto.setDate(Validation.getStrictDate(sc.nextLine()));
                            System.out.print(Message.ENTER_AMOUNT);
                            dto.setAmount(Validation.getPositiveDouble(sc.nextLine()));
                            System.out.print(Message.ENTER_CONTENT);
                            dto.setContent(Validation.getString(sc.nextLine()));
                            controller.addExpense(dto);
                            break;

                        case Constants.MENU_DISPLAY:
                            // Check kho rong ngay truoc khi in bang chi phi
                            controller.checkEmpty();
                            System.out.println(Message.TITLE_DISPLAY);
                            controller.displayExpenses();
                            break;

                        case Constants.MENU_DELETE:
                            // Check kho rong ngay truoc khi hoi nhap Id can xoa
                            controller.checkEmpty();
                            System.out.println(Message.TITLE_DELETE);
                            System.out.print(Message.ENTER_ID);
                            dto.setId(Validation.getInt(
                                    sc.nextLine(),
                                    Constants.MIN_ID,
                                    Integer.MAX_VALUE
                            ));
                            controller.deleteExpense(dto);
                            break;

                        case Constants.MENU_QUIT:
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
