package dto;

import constants.Constants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SalaryHistoryResponseDTO {

    private final String id;
    private final String name;
    private final int age;
    private final double salary;
    private final String status;
    private final LocalDate date;

    // Khoi tao du lieu mot dong lich su luong tra ve cho View
    public SalaryHistoryResponseDTO(
            String newId,
            String newName,
            int newAge,
            double newSalary,
            String newStatus,
            LocalDate newDate
    ) {
        this.id = newId;
        this.name = newName;
        this.age = newAge;
        this.salary = newSalary;
        this.status = newStatus;
        this.date = newDate;
    }

    // Dinh dang ban ghi thanh mot dong trong bang lich su
    @Override
    public String toString() {
        String formattedDate = this.date.format(
                DateTimeFormatter.ofPattern(Constants.DATE_PATTERN)
        );

        return String.format(
                Constants.TABLE_ROW_FORMAT,
                this.id,
                this.name,
                this.age,
                this.salary,
                this.status,
                formattedDate
        );
    }
}
