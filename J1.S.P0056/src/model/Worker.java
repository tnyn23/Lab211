package model;

public class Worker {

    private String workerId = "";
    private String workerName = "";
    private int age = 0;
    private double salary = 0.0;
    private String workLocation = "";

    /**
     * Khoi tao doi tuong Worker rong voi gia tri mac dinh.
     */
    public Worker() {
        // Giu nguyen cac gia tri mac dinh da khai bao o truong.
    }

    /**
     * Khoi tao doi tuong Worker voi day du cac truong bat buoc.
     */
    public Worker(
            String newWorkerId,
            String newWorkerName,
            int newAge,
            double newSalary,
            String newWorkLocation
    ) {
        // Gan tat ca cac truong tu tham so constructor.
        this.workerId = newWorkerId;
        this.workerName = newWorkerName;
        this.age = newAge;
        this.salary = newSalary;
        this.workLocation = newWorkLocation;
    }

    /**
     * Tra ve ma Id cong nhan.
     */
    public String getWorkerId() {
        // Tra ve Id cong nhan da luu.
        return this.workerId;
    }

    /**
     * Cap nhat ma Id cong nhan.
     */
    public void setWorkerId(String newWorkerId) {
        // Gan Id cong nhan moi.
        this.workerId = newWorkerId;
    }

    /**
     * Tra ve ten cong nhan.
     */
    public String getWorkerName() {
        // Tra ve ten cong nhan da luu.
        return this.workerName;
    }

    /**
     * Cap nhat ten cong nhan.
     */
    public void setWorkerName(String newWorkerName) {
        // Gan ten cong nhan moi.
        this.workerName = newWorkerName;
    }

    /**
     * Tra ve tuoi cong nhan.
     */
    public int getAge() {
        // Tra ve tuoi cong nhan da luu.
        return this.age;
    }

    /**
     * Cap nhat tuoi cong nhan.
     */
    public void setAge(int newAge) {
        // Gan tuoi cong nhan moi.
        this.age = newAge;
    }

    /**
     * Tra ve muc luong hien tai cua cong nhan.
     */
    public double getSalary() {
        // Tra ve muc luong cong nhan da luu.
        return this.salary;
    }

    /**
     * Cap nhat muc luong hien tai cua cong nhan.
     */
    public void setSalary(double newSalary) {
        // Gan muc luong cong nhan moi.
        this.salary = newSalary;
    }

    /**
     * Tra ve noi lam viec cua cong nhan.
     */
    public String getWorkLocation() {
        // Tra ve noi lam viec da luu.
        return this.workLocation;
    }

    /**
     * Cap nhat noi lam viec cua cong nhan.
     */
    public void setWorkLocation(String newWorkLocation) {
        // Gan noi lam viec moi.
        this.workLocation = newWorkLocation;
    }
}
