package main;

import constants.Constants;
import constants.Message;
import controller.ExpenseController;
import dto.ExpenseRequestDTO;
import java.util.List;
import java.util.Scanner;
import utils.FileUtils;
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
                    StringBuilder errorBuilder = new StringBuilder();
                    List<ExpenseRequestDTO> importList = null;
                    String filePath = "";

                    // Xu ly chuc nang tuong ung voi lua chon menu
                    switch (choice) {
                        case Constants.MENU_ADD:
                            // Nhap duong dan file va goi controller doc chi phi 1 lan
                            System.out.println(Message.TITLE_ADD);
                            System.out.print(Message.ENTER_FILE_PATH);
                            filePath = Validation.getString(sc.nextLine());
                            importList = FileUtils.readExpenseList(filePath, errorBuilder);
                            controller.addExpenses(importList);

                            // In danh sach loi tung dong neu file co dong khong hop le
                            if (errorBuilder.length() > 0) {
                                System.out.println(errorBuilder.toString());
                            }
                            break;

                        case Constants.MENU_DISPLAY:
                            // Hien thi bang danh sach chi phi kem tong tien
                            System.out.println(Message.TITLE_DISPLAY);
                            controller.displayExpenses();
                            break;

                        case Constants.MENU_DELETE:
                            // Nhap ma Id can xoa va goi controller xu ly 1 lan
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
