package model;

import constants.SalaryStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Worker {

    private final String id;
    private final String name;
    private final int age;
    private final String workLocation;
    private final List<SalaryHistory> historyList = new ArrayList<>();

    // Khoi tao Worker va ghi nhan muc luong khoi diem vao historyList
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
        this.workLocation = newLocation;
        this.historyList.add(
                new SalaryHistory(newSalary, SalaryStatus.UP, LocalDate.now())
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

    // Lay muc luong hien tai tu ban ghi moi nhat o cuoi historyList
    public double getCurrentSalary() {
        SalaryHistory latest = this.historyList.get(this.historyList.size() - 1);

        return latest.getSalaryAfter();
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
