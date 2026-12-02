package main;

import constants.Constants;
import constants.Message;
import controller.SearchController;
import dto.SearchDto;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Reads validated user input, packs DTO, and invokes controller.
     */
    public static void main(String [] argsArray) {
        SearchController searchController = new SearchController();
        SearchDto searchDto = new SearchDto();
        String rawInput = "";
        int arraySize = 0;
        int searchValue = 0;
        boolean isSizeValid = false;
        boolean isValueValid = false;

        // Open scanner with try-with-resources to close resource safely.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Read and validate positive array size.
            while (!isSizeValid) {
                System.out.println(Message.PROMPT_ARRAY_SIZE);
                rawInput = inputScanner.nextLine();

                try {
                    arraySize = Validation.parseIntInRange(
                            rawInput,
                            Constants.MIN_ARRAY_SIZE,
                            Constants.MAX_ARRAY_SIZE
                    );
                    isSizeValid = true;
                } catch (InvalidInputException | OutOfRangeException ex) {
                    System.out.println(ex.getMessage());
                }
            }

            // Read and validate target search integer.
            while (!isValueValid) {
                System.out.println(Message.PROMPT_SEARCH_VALUE);
                rawInput = inputScanner.nextLine();

                try {
                    searchValue = Validation.parseInt(rawInput);
                    isValueValid = true;
                } catch (InvalidInputException ex) {
                    System.out.println(ex.getMessage());
                }
            }

            // Pack validated inputs into DTO and execute search flow.
            searchDto.setArraySize(arraySize);
            searchDto.setSearchValue(searchValue);
            searchController.processLinearSearch(searchDto);
        }
    }
}
