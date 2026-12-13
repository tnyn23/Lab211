package dto;

import constants.Constants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ExpenseResponseDTO {

    private final int id;
    private final LocalDate date;
    private final double amount;
    private final String content;

    // Khoi tao du lieu mot dong chi phi tra ve cho View
    public ExpenseResponseDTO(
            int newId,
            LocalDate newDate,
            double newAmount,
            String newContent
    ) {
        this.id = newId;
        this.date = newDate;
        this.amount = newAmount;
        this.content = newContent;
    }

    // Lay so tien de phuc vu tinh tong chi phi
    public double getAmount() {
        return this.amount;
    }

    // Dinh dang khoan chi phi thanh mot dong trong bang hien thi
    @Override
    public String toString() {
        String formattedDate = this.date.format(
                DateTimeFormatter.ofPattern(Constants.DATE_DISPLAY_PATTERN, Locale.ENGLISH)
        );

        return String.format(
                Constants.ROW_FORMAT,
                this.id,
                formattedDate,
                this.amount,
                this.content
        );
    }
}
