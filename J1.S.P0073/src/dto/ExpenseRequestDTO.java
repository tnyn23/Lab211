package dto;

import java.time.LocalDate;

public class ExpenseRequestDTO {

    private int id = 0;
    private LocalDate date = LocalDate.now();
    private double amount = 0.0;
    private String content = "";

    // Khoi tao ExpenseRequestDTO rong
    public ExpenseRequestDTO() {
    }

    // Lay ma Id can xoa
    public int getId() {
        return this.id;
    }

    // Gan ma Id can xoa
    public void setId(int newId) {
        this.id = newId;
    }

    // Lay ngay chi tieu
    public LocalDate getDate() {
        return this.date;
    }

    // Gan ngay chi tieu
    public void setDate(LocalDate newDate) {
        this.date = newDate;
    }

    // Lay so tien chi tieu
    public double getAmount() {
        return this.amount;
    }

    // Gan so tien chi tieu
    public void setAmount(double newAmount) {
        this.amount = newAmount;
    }

    // Lay noi dung chi tieu
    public String getContent() {
        return this.content;
    }

    // Gan noi dung chi tieu
    public void setContent(String newContent) {
        this.content = newContent;
    }
}
