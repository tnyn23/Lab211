package main;

import constants.Constants;
import constants.Message;
import controller.ShapeController;
import dto.ShapeRequestDTO;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Diem vao chuong trinh tinh toan cac hinh hoc.
     */
    public static void main(String [] argsArray) {
        Main app = new Main();

        // Chay luong doi tuong de tranh dung bien static trong Main.
        app.run();
    }

    /**
     * Doc kich thuoc cac hinh tu nguoi dung va goi controller tinh toan mot lan.
     */
    private void run() {
        ShapeController shapeController = new ShapeController();
        double rectangleWidth = 0.0;
        double rectangleLength = 0.0;
        double circleRadius = 0.0;
        double [] triangleSideArray = new double [Constants.TRIANGLE_SIDE_COUNT];
        ShapeRequestDTO requestDto = null;

        // Mo Scanner bang try-with-resources de dam bao dong tai nguyen.
        try (Scanner inputScanner = new Scanner(System.in)) {
            System.out.println(Message.PROGRAM_HEADER);

            // Doc kich thuoc hop le cho hinh chu nhat, hinh tron va tam giac.
            rectangleWidth = this.readPositiveDouble(
                    inputScanner,
                    Message.PROMPT_RECTANGLE_WIDTH);
            rectangleLength = this.readPositiveDouble(
                    inputScanner,
                    Message.PROMPT_RECTANGLE_LENGTH);
            circleRadius = this.readPositiveDouble(
                    inputScanner,
                    Message.PROMPT_CIRCLE_RADIUS);
            triangleSideArray = this.readValidTriangleSides(inputScanner);

            // Dong goi du lieu vao request DTO va goi controller dung mot lan.
            requestDto = new ShapeRequestDTO(
                    rectangleWidth,
                    rectangleLength,
                    circleRadius,
                    triangleSideArray[0],
                    triangleSideArray[1],
                    triangleSideArray[2]);
            shapeController.handleCalculateShapes(requestDto);
        }
    }

    /**
     * Lap lai yeu cau nhap cho den khi nguoi dung nhap so thuc duong hop le.
     */
    private double readPositiveDouble(Scanner inputScanner, String promptText) {
        double parsedValue = 0.0;
        String rawInput = "";
        boolean isValid = false;

        // Lap cho den khi dau vao la so thuc huu han lon hon 0.
        while (!isValid) {
            System.out.print(promptText);
            rawInput = inputScanner.nextLine();

            try {
                parsedValue = Validation.parsePositiveDouble(rawInput);
                isValid = true;
            } catch (InvalidInputException | OutOfRangeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return parsedValue;
    }

    /**
     * Lap lai nhap ba canh tam giac cho den khi thoa bat dang thuc tam giac.
     */
    private double [] readValidTriangleSides(Scanner inputScanner) {
        double [] sideArray = new double [Constants.TRIANGLE_SIDE_COUNT];
        double sideA = 0.0;
        double sideB = 0.0;
        double sideC = 0.0;
        boolean isValidTriangle = false;

        // Yeu cau nhap lai ca ba canh neu vi pham bat dang thuc tam giac.
        while (!isValidTriangle) {
            sideA = this.readPositiveDouble(inputScanner, Message.PROMPT_TRIANGLE_SIDE_A);
            sideB = this.readPositiveDouble(inputScanner, Message.PROMPT_TRIANGLE_SIDE_B);
            sideC = this.readPositiveDouble(inputScanner, Message.PROMPT_TRIANGLE_SIDE_C);

            if (Validation.isValidTriangle(sideA, sideB, sideC)) {
                sideArray[0] = sideA;
                sideArray[1] = sideB;
                sideArray[2] = sideC;
                isValidTriangle = true;
            } else {
                System.out.println(Message.ERROR_INVALID_TRIANGLE);
            }
        }

        return sideArray;
    }
}
