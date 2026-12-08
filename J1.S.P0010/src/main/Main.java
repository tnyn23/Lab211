package main;

import constants.Message;
import controller.SearchController;
import dto.SearchRequestDTO;
import java.util.Scanner;
import utils.Validation;

public class Main {

    // Diem khoi chay chuong trinh Linear Search
    public static void main(String [] argsArray) {
        SearchController controller = new SearchController();

        // Mo Scanner bang try-with-resources de tu dong dong an toan
        try (Scanner sc = new Scanner(System.in)) {
            int size = Main.readPositiveSize(sc);
            int target = Main.readTargetInt(sc);

            controller.search(new SearchRequestDTO(size, target));
        }
    }

    // Lap nhap kich thuoc mang cho den khi nhan duoc so nguyen >= 1
    private static int readPositiveSize(Scanner sc) {
        // Lap den khi nguoi dung nhap kich thuoc mang hop le
        while (true) {
            System.out.print(Message.ENTER_SIZE);

            // Goi Validation kiem tra so nguyen duong
            try {
                return Validation.getPositiveSize(sc.nextLine());
            } catch (Exception e) {
                // In thong bao loi va cho nhap lai
                System.out.println(e.getMessage());
            }
        }
    }

    // Lap nhap gia tri can tim cho den khi nhan duoc so nguyen hop le
    private static int readTargetInt(Scanner sc) {
        // Lap den khi nguoi dung nhap so nguyen hop le
        while (true) {
            System.out.print(Message.ENTER_SEARCH);

            // Goi Validation kiem tra dinh dang so nguyen
            try {
                return Validation.getInt(sc.nextLine());
            } catch (Exception e) {
                // In thong bao loi va cho nhap lai
                System.out.println(e.getMessage());
            }
        }
    }
}
