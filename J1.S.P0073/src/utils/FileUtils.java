package utils;

import constants.Constants;
import constants.Message;
import dto.ExpenseRequestDTO;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class FileUtils {

    private FileUtils() {
    }

    // Doc danh sach chi phi hop le tu file va gom thong bao cac dong loi
    public static List<ExpenseRequestDTO> readExpenseList(
            String filePath, StringBuilder errorBuilder) throws Exception {
        File file = new File(filePath);
        List<ExpenseRequestDTO> validList = new ArrayList<>();

        // Bao loi neu duong dan khong ton tai hoac la thu muc
        if (!file.exists() || !file.isFile()) {
            throw new Exception(Message.FILE_NOT_FOUND);
        }

        // Mo va tu dong dong file an toan bang try-with-resources
        try (BufferedReader reader = new BufferedReader(
                new FileReader(file, StandardCharsets.UTF_8))) {
            String line = "";
            int lineNumber = 0;

            // Doc va kiem tra tung dong trong file
            while ((line = reader.readLine()) != null) {
                lineNumber = (lineNumber + 1);

                // Bo qua cac dong chi chua khoang trang
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Tach cot va kiem tra du lieu cua dong hien tai
                try {
                    String [] partArray = line.split(
                            Constants.FILE_DELIMITER,
                            Constants.SPLIT_LIMIT
                    );
                    ExpenseRequestDTO itemDto = new ExpenseRequestDTO();

                    // Bao loi neu dong thieu hoac thua 3 cot Date, Amount, Content
                    if (partArray.length != Constants.EXPECTED_COLUMNS) {
                        throw new Exception(Message.INVALID_LINE_FORMAT);
                    }

                    itemDto.setDate(Validation.getStrictDate(partArray[0]));
                    itemDto.setAmount(Validation.getPositiveDouble(partArray[1]));
                    itemDto.setContent(Validation.getString(partArray[2]));
                    validList.add(itemDto);
                } catch (Exception e) {
                    // Xuong dong giua cac thong bao loi trong StringBuilder
                    if (errorBuilder.length() > 0) {
                        errorBuilder.append("\n");
                    }

                    errorBuilder.append(String.format(
                            Message.FILE_LINE_ERROR,
                            lineNumber,
                            e.getMessage()
                    ));
                }
            }
        } catch (IOException e) {
            // Bao loi neu qua trinh doc file gap su co I/O
            throw new Exception(Message.FILE_READ_ERROR);
        }

        // Bao loi neu file rong hoac chi toan dong trang
        if (validList.isEmpty() && (errorBuilder.length() == 0)) {
            throw new Exception(Message.EMPTY_FILE);
        }

        return validList;
    }
}
