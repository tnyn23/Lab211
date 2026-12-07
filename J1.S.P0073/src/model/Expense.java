package model;

import java.time.LocalDate;

public class Expense {

    private final int id;
    private final LocalDate date;
    private final double amount;
    private final String content;

    // Khoi tao doi tuong khoan chi phi Expense
    public Expense(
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

    // Lay ma Id khoan chi phi
    public int getId() {
        return this.id;
    }

    // Lay ngay chi tieu
    public LocalDate getDate() {
        return this.date;
    }

    // Lay so tien chi tieu
    public double getAmount() {
        return this.amount;
    }

    // Lay noi dung chi tieu
    public String getContent() {
        return this.content;
    }
}
