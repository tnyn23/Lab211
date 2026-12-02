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
     * Application entry point for the Shape Calculator program.
     */
    public static void main(String [] argsArray) {
        Main app = new Main();

        // Start instance workflow to avoid static state fields in Main.
        app.run();
    }

    /**
     * Collects shape inputs from the user and delegates calculation once to the controller.
     */
    private void run() {
        ShapeController shapeController = new ShapeController();
        double rectangleWidth = 0.0;
        double rectangleLength = 0.0;
        double circleRadius = 0.0;
        double [] triangleSideArray = new double [Constants.TRIANGLE_SIDE_COUNT];
        ShapeRequestDTO requestDto = null;

        // Open Scanner with try-with-resources to guarantee resource cleanup.
        try (Scanner inputScanner = new Scanner(System.in)) {
            System.out.println(Message.PROGRAM_HEADER);

            // Read validated dimensions for rectangle, circle, and triangle.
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

            // Pack all inputs into request DTO and invoke controller exactly once.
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
     * Repeatedly prompts until the user enters a valid positive double.
     */
    private double readPositiveDouble(Scanner inputScanner, String promptText) {
        double parsedValue = 0.0;
        String rawInput = "";
        boolean isValid = false;

        // Loop until input parses as a finite number strictly greater than zero.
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
     * Repeatedly prompts for three triangle sides until triangle inequality is satisfied.
     */
    private double [] readValidTriangleSides(Scanner inputScanner) {
        double [] sideArray = new double [Constants.TRIANGLE_SIDE_COUNT];
        double sideA = 0.0;
        double sideB = 0.0;
        double sideC = 0.0;
        boolean isValidTriangle = false;

        // Re-prompt all three sides whenever triangle inequality fails.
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
