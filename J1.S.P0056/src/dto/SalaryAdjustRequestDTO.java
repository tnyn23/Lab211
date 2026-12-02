package dto;

public class SalaryAdjustRequestDTO {

    private String workerId = "";
    private double adjustAmount = 0.0;

    /**
     * Khoi tao SalaryAdjustRequestDTO rong voi gia tri mac dinh.
     */
    public SalaryAdjustRequestDTO() {
        // Giu nguyen cac gia tri mac dinh da khai bao o truong.
    }

    /**
     * Tra ve Id cong nhan muc tieu.
     */
    public String getWorkerId() {
        // Tra ve Id cong nhan da luu.
        return this.workerId;
    }

    /**
     * Cap nhat Id cong nhan muc tieu.
     */
    public void setWorkerId(String newWorkerId) {
        // Gan Id cong nhan moi.
        this.workerId = newWorkerId;
    }

    /**
     * Tra ve so tien dieu chinh luong.
     */
    public double getAdjustAmount() {
        // Tra ve so tien dieu chinh da luu.
        return this.adjustAmount;
    }

    /**
     * Cap nhat so tien dieu chinh luong.
     */
    public void setAdjustAmount(double newAdjustAmount) {
        // Gan so tien dieu chinh moi.
        this.adjustAmount = newAdjustAmount;
    }
}
