package dto;

public class WorkerRequestDTO {

    private String workerId = "";
    private String workerName = "";
    private int age = 0;
    private double salary = 0.0;
    private String workLocation = "";

    /**
     * Khoi tao WorkerRequestDTO rong voi gia tri mac dinh.
     */
    public WorkerRequestDTO() {
        // Giu nguyen cac gia tri mac dinh da khai bao o truong.
    }

    /**
     * Tra ve Id cong nhan yeu cau.
     */
    public String getWorkerId() {
        // Tra ve Id cong nhan da luu.
        return this.workerId;
    }

    /**
     * Cap nhat Id cong nhan yeu cau.
     */
    public void setWorkerId(String newWorkerId) {
        // Gan Id cong nhan moi.
        this.workerId = newWorkerId;
    }

    /**
     * Tra ve ten cong nhan yeu cau.
     */
    public String getWorkerName() {
        // Tra ve ten cong nhan da luu.
        return this.workerName;
    }

    /**
     * Cap nhat ten cong nhan yeu cau.
     */
    public void setWorkerName(String newWorkerName) {
        // Gan ten cong nhan moi.
        this.workerName = newWorkerName;
    }

    /**
     * Tra ve tuoi cong nhan yeu cau.
     */
    public int getAge() {
        // Tra ve tuoi cong nhan da luu.
        return this.age;
    }

    /**
     * Cap nhat tuoi cong nhan yeu cau.
     */
    public void setAge(int newAge) {
        // Gan tuoi cong nhan moi.
        this.age = newAge;
    }

    /**
     * Tra ve muc luong ban dau cua cong nhan.
     */
    public double getSalary() {
        // Tra ve muc luong cong nhan da luu.
        return this.salary;
    }

    /**
     * Cap nhat muc luong ban dau cua cong nhan.
     */
    public void setSalary(double newSalary) {
        // Gan muc luong cong nhan moi.
        this.salary = newSalary;
    }

    /**
     * Tra ve noi lam viec yeu cau.
     */
    public String getWorkLocation() {
        // Tra ve noi lam viec da luu.
        return this.workLocation;
    }

    /**
     * Cap nhat noi lam viec yeu cau.
     */
    public void setWorkLocation(String newWorkLocation) {
        // Gan noi lam viec moi.
        this.workLocation = newWorkLocation;
    }
}
