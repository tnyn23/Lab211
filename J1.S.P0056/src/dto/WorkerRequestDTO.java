package dto;

import constants.SalaryStatus;

public class WorkerRequestDTO {

    private String id = "";
    private String name = "";
    private int age = 0;
    private double salary = 0.0;
    private String location = "";
    private SalaryStatus status = SalaryStatus.UP;

    // Khoi tao WorkerRequestDTO rong
    public WorkerRequestDTO() {
    }

    // Lay ma Id cong nhan
    public String getId() {
        return this.id;
    }

    // Gan ma Id cong nhan
    public void setId(String newId) {
        this.id = newId;
    }

    // Lay ten cong nhan
    public String getName() {
        return this.name;
    }

    // Gan ten cong nhan
    public void setName(String newName) {
        this.name = newName;
    }

    // Lay tuoi cong nhan
    public int getAge() {
        return this.age;
    }

    // Gan tuoi cong nhan
    public void setAge(int newAge) {
        this.age = newAge;
    }

    // Lay muc luong hoac so tien dieu chinh
    public double getSalary() {
        return this.salary;
    }

    // Gan muc luong hoac so tien dieu chinh
    public void setSalary(double newSalary) {
        this.salary = newSalary;
    }

    // Lay dia diem lam viec
    public String getLocation() {
        return this.location;
    }

    // Gan dia diem lam viec
    public void setLocation(String newLocation) {
        this.location = newLocation;
    }

    // Lay trang thai tang hoac giam luong
    public SalaryStatus getStatus() {
        return this.status;
    }

    // Gan trang thai tang hoac giam luong
    public void setStatus(SalaryStatus newStatus) {
        this.status = newStatus;
    }
}
