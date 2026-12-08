package main;

import constants.Constants;
import constants.Message;
import controller.CountryController;
import dto.CountryRequestDTO;
import java.util.Scanner;
import utils.Validation;

public class Main {

    // Diem khoi chay chuong trinh va dieu khien menu East Asia Countries
    public static void main(String [] argsArray) {
        CountryController controller = new CountryController();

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
                    CountryRequestDTO dto = new CountryRequestDTO();

                    // Dieu huong xu ly theo lua chon menu
                    switch (choice) {
                        case Constants.MENU_ADD:
                            // Nhap thong tin quoc gia Dong A moi
                            System.out.print(Message.ENTER_CODE);
                            dto.setCode(Validation.getString(sc.nextLine()));
                            System.out.print(Message.ENTER_NAME);
                            dto.setName(Validation.getString(sc.nextLine()));
                            System.out.print(Message.ENTER_AREA);
                            dto.setArea(Validation.getPositiveDouble(sc.nextLine()));
                            System.out.print(Message.ENTER_TERRAIN);
                            dto.setTerrain(Validation.getString(sc.nextLine()));
                            controller.addCountry(dto);
                            break;

                        case Constants.MENU_RECENT:
                            // Hien thi thong tin quoc gia vua nhap gan nhat
                            controller.displayRecentCountry();
                            break;

                        case Constants.MENU_SEARCH:
                            // Nhap tu khoa ten quoc gia can tim
                            System.out.print(Message.ENTER_SEARCH_NAME);
                            dto.setName(Validation.getString(sc.nextLine()));
                            controller.searchCountry(dto);
                            break;

                        case Constants.MENU_SORT:
                            // Hien thi danh sach quoc gia sap xep theo ten tang dan
                            controller.displaySortedCountries();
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
