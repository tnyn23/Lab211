package dto;

public class LoginResponseDTO {

    private final boolean loginSuccess;
    private final String statusMessage;
    private final String accountLabel;
    private final String accountNumber;
    private final String sessionCountLabel;
    private final int totalSessionCount;

    /**
     * Khoi tao LoginResponseDTO voi thong tin hien thi theo ngon ngu da chon.
     */
    public LoginResponseDTO(
            boolean isSuccess,
            String newStatusMessage,
            String newAccountLabel,
            String newAccountNumber,
            String newSessionCountLabel,
            int newTotalSessionCount) {
        // Luu cac thuoc tinh phan hoi bat bien de hien thi tai EbankView.
        this.loginSuccess = isSuccess;
        this.statusMessage = newStatusMessage;
        this.accountLabel = newAccountLabel;
        this.accountNumber = newAccountNumber;
        this.sessionCountLabel = newSessionCountLabel;
        this.totalSessionCount = newTotalSessionCount;
    }

    /**
     * Tra ve trang thai dang nhap thanh cong hay khong.
     */
    public boolean isLoginSuccess() {
        return this.loginSuccess;
    }

    /**
     * Tra ve thong bao ket qua dang nhap theo ngon ngu da chon.
     */
    public String getStatusMessage() {
        return this.statusMessage;
    }

    /**
     * Tra ve nhan hien thi so tai khoan da dang nhap theo ngon ngu.
     */
    public String getAccountLabel() {
        return this.accountLabel;
    }

    /**
     * Tra ve so tai khoan da dang nhap.
     */
    public String getAccountNumber() {
        return this.accountNumber;
    }

    /**
     * Tra ve nhan hien thi tong so phien dang nhap theo ngon ngu.
     */
    public String getSessionCountLabel() {
        return this.sessionCountLabel;
    }

    /**
     * Tra ve tong so phien dang nhap da duoc ghi nhan.
     */
    public int getTotalSessionCount() {
        return this.totalSessionCount;
    }
}
