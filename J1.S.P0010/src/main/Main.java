package main;

import constants.Constants;
import constants.Message;
import controller.SearchController;
import dto.SearchRequestDTO;
import exception.InvalidInputException;
import exception.OutOfRangeException;
import java.util.Scanner;
import utils.Validation;

public class Main {

    /**
     * Doc du lieu hop le tu nguoi dung, dong goi RequestDTO va goi controller mot lan.
     */
    public static void main(String [] argsArray) {
        SearchController searchController = new SearchController();
        SearchRequestDTO requestDto = new SearchRequestDTO();
        String rawInput = "";
        int arraySize = 0;
        int searchValue = 0;
        boolean isSizeValid = false;
        boolean isValueValid = false;

        // Mo Scanner bang try-with-resources de dong tai nguyen an toan.
        try (Scanner inputScanner = new Scanner(System.in)) {

            // Doc va kiem tra kich thuoc mang la so nguyen duong.
            while (!isSizeValid) {
                System.out.println(Message.PROMPT_ARRAY_SIZE);
                rawInput = inputScanner.nextLine();

                // Chuyen doi va kiem tra kich thuoc mang nam trong khoang cho phep.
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

            // Doc va kiem tra gia tri so nguyen can tim kiem.
            while (!isValueValid) {
                System.out.println(Message.PROMPT_SEARCH_VALUE);
                rawInput = inputScanner.nextLine();

                // Chuyen doi gia tri tim kiem sang so nguyen va in loi neu sai.
                try {
                    searchValue = Validation.parseInt(rawInput);
                    isValueValid = true;
                } catch (InvalidInputException ex) {
                    System.out.println(ex.getMessage());
                }
            }

            // Dong goi du lieu hop le vao RequestDTO va goi controller dung mot lan.
            requestDto.setArraySize(arraySize);
            requestDto.setSearchValue(searchValue);
            searchController.processLinearSearch(requestDto);
        }
    }
}
