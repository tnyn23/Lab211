package dto;

public class LoginResponseDTO {

    private final boolean loginSuccess;
    private final String statusMessage;
    private final String accountLabel;
    private final String accountNumber;
    private final String sessionCountLabel;
    private final int totalSessionCount;

    /**
     * Constructs a LoginResponseDTO with localized presentation details.
     */
    public LoginResponseDTO(
            boolean isSuccess,
            String newStatusMessage,
            String newAccountLabel,
            String newAccountNumber,
            String newSessionCountLabel,
            int newTotalSessionCount) {
        // Store immutable response attributes for rendering in EbankView.
        this.loginSuccess = isSuccess;
        this.statusMessage = newStatusMessage;
        this.accountLabel = newAccountLabel;
        this.accountNumber = newAccountNumber;
        this.sessionCountLabel = newSessionCountLabel;
        this.totalSessionCount = newTotalSessionCount;
    }

    /**
     * Returns whether login succeeded.
     */
    public boolean isLoginSuccess() {
        return this.loginSuccess;
    }

    /**
     * Returns the localized login status message.
     */
    public String getStatusMessage() {
        return this.statusMessage;
    }

    /**
     * Returns the localized label for the logged-in account number.
     */
    public String getAccountLabel() {
        return this.accountLabel;
    }

    /**
     * Returns the logged-in account number.
     */
    public String getAccountNumber() {
        return this.accountNumber;
    }

    /**
     * Returns the localized label for total recorded login sessions.
     */
    public String getSessionCountLabel() {
        return this.sessionCountLabel;
    }

    /**
     * Returns the total number of recorded login sessions.
     */
    public int getTotalSessionCount() {
        return this.totalSessionCount;
    }
}
