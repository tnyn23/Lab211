package model;

import java.util.ArrayList;
import java.util.List;

public class Worker {

    private final String id;
    private final String name;
    private final int age;
    private double currentSalary = 0.0;
    private final String workLocation;
    private final List<SalaryHistory> historyList = new ArrayList<>();

    // Khoi tao doi tuong Worker voi thong tin ban dau
    public Worker(
            String newId,
            String newName,
            int newAge,
            double newSalary,
            String newLocation
    ) {
        this.id = newId;
        this.name = newName;
        this.age = newAge;
        this.currentSalary = newSalary;
        this.workLocation = newLocation;
    }

    // Lay ma Id cong nhan
    public String getId() {
        return this.id;
    }

    // Lay ten cong nhan
    public String getName() {
        return this.name;
    }

    // Lay tuoi cong nhan
    public int getAge() {
        return this.age;
    }

    // Lay muc luong hien tai
    public double getCurrentSalary() {
        return this.currentSalary;
    }

    // Cap nhat muc luong hien tai
    public void setCurrentSalary(double newSalary) {
        this.currentSalary = newSalary;
    }

    // Lay noi lam viec cua cong nhan
    public String getWorkLocation() {
        return this.workLocation;
    }

    // Lay ban sao danh sach lich su luong
    public List<SalaryHistory> getHistoryList() {
        return new ArrayList<>(this.historyList);
    }

    // Them ban ghi lich su thay doi luong moi
    public void addHistory(SalaryHistory newHistory) {
        this.historyList.add(newHistory);
    }
}
