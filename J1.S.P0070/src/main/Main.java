package main;

import constants.Constants;
import constants.Message;
import controller.EbankController;
import dto.LoginRequestDTO;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import utils.CaptchaUtils;
import utils.Validation;

public class Main {

    // Diem khoi chay chuong trinh va dieu khien menu chon ngon ngu Ebank
    public static void main(String [] argsArray) {
        EbankController controller = new EbankController();

        // Mo Scanner bang try-with-resources de tu dong dong an toan
        try (Scanner sc = new Scanner(System.in)) {

            // Lap menu cho den khi nguoi dung chon Exit
            while (true) {
                System.out.println(Message.MENU);
                System.out.print(Message.ENTER_CHOICE);

                // Bat va in thong bao loi khi nhap sai lua chon menu
                try {
                    int choice = Validation.getInt(
                            sc.nextLine(),
                            Constants.MENU_VI,
                            Constants.MENU_EXIT
                    );
                    String langCode = Constants.LANG_EN;
                    ResourceBundle bundle = null;
                    String account = "";
                    String password = "";

                    // Thoat chuong trinh ngay khi chon Exit
                    if (choice == Constants.MENU_EXIT) {
                        return;
                    }

                    // Chon ma ngon ngu Tieng Viet hoac Tieng Anh
                    if (choice == Constants.MENU_VI) {
                        langCode = Constants.LANG_VI;
                    }

                    bundle = ResourceBundle.getBundle(
                            Constants.BUNDLE_BASE,
                            Locale.forLanguageTag(langCode)
                    );
                    account = Main.readByRegex(
                            sc,
                            bundle.getString(Message.KEY_ACCOUNT),
                            Constants.ACCOUNT_REGEX,
                            bundle.getString(Message.KEY_ERR_ACCOUNT)
                    );
                    password = Main.readByRegex(
                            sc,
                            bundle.getString(Message.KEY_PASSWORD),
                            Constants.PASSWORD_REGEX,
                            bundle.getString(Message.KEY_ERR_PASSWORD)
                    );
                    Main.verifyCaptcha(sc, bundle);
                    controller.login(new LoginRequestDTO(account, password, langCode));
                } catch (Exception e) {
                    // Hien thi thong bao loi lua chon menu
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    // Lap nhap lieu cho den khi chuoi khop Regex (dung cho Account va Password)
    private static String readByRegex(
            Scanner sc,
            String prompt,
            String regex,
            String errorMsg
    ) {
        // Lap den khi nguoi dung nhap dung dinh dang yeu cau
        while (true) {
            System.out.print(prompt);

            // Goi Validation kiem tra theo bieu thuc chinh quy
            try {
                return Validation.getByRegex(sc.nextLine(), regex, errorMsg);
            } catch (Exception e) {
                // In thong bao loi theo ngon ngu va cho nhap lai
                System.out.println(e.getMessage());
            }
        }
    }

    // Sinh Captcha moi va yeu cau nhap lai den khi trung khop
    private static void verifyCaptcha(Scanner sc, ResourceBundle bundle) {
        StringBuilder labelBuilder = new StringBuilder();
        String generated = "";

        // Lap sinh Captcha va doi chieu voi du lieu nhap
        while (true) {
            generated = CaptchaUtils.generateCaptcha();
            labelBuilder.setLength(0);
            labelBuilder.append(bundle.getString(Message.KEY_CAPTCHA));
            labelBuilder.append(generated);
            System.out.println(labelBuilder.toString());
            System.out.print(bundle.getString(Message.KEY_CAPTCHA_INPUT));

            // Kiem tra chuoi Captcha nguoi dung go vao
            try {
                Validation.checkCaptcha(
                        sc.nextLine(),
                        generated,
                        bundle.getString(Message.KEY_ERR_CAPTCHA)
                );
                return;
            } catch (Exception e) {
                // In loi Captcha sai va sinh ma moi o vong tiep theo
                System.out.println(e.getMessage());
            }
        }
    }
}
