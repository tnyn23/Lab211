package model;

import constants.SalaryStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Worker {

    private final String id;
    private final String name;
    private final int age;
    private double salary = 0.0;
    private final String workLocation;
    private final List<SalaryHistory> historyList = new ArrayList<>();

    // Khoi tao Worker va ghi nhan muc luong START vao historyList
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
        this.salary = newSalary;
        this.workLocation = newLocation;
        this.historyList.add(
                new SalaryHistory(newSalary, SalaryStatus.START, LocalDate.now())
        );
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

    // Lay muc luong cua cong nhan
    public double getSalary() {
        return this.salary;
    }

    // Cap nhat muc luong cua cong nhan
    public void setSalary(double newSalary) {
        this.salary = newSalary;
    }

    // Lay noi lam viec cua cong nhan
    public String getWorkLocation() {
        return this.workLocation;
    }

    // Lay ban sao danh sach lich su luong
    public List<SalaryHistory> getHistoryList() {
        List<SalaryHistory> copyHistoryList = new ArrayList<>(this.historyList);

        return copyHistoryList;
    }

    // Them ban ghi lich su thay doi luong moi
    public void addHistory(SalaryHistory newHistory) {
        this.historyList.add(newHistory);
    }
}
