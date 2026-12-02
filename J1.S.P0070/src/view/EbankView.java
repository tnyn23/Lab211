package view;

import dto.LoginResponseDTO;

public class EbankView {

    private String displayMessage = "";
    private LoginResponseDTO loginResponseDTO = null;

    /**
     * Sets a plain text message to render and clears any previous DTO payload.
     */
    public void setDisplayMessage(String newDisplayMessage) {
        // Assign message attribute and clear response DTO reference.
        this.displayMessage = newDisplayMessage;
        this.loginResponseDTO = null;
    }

    /**
     * Sets a login response DTO to render and clears any plain text message.
     */
    public void setLoginResponseDTO(LoginResponseDTO newLoginResponseDTO) {
        // Assign DTO attribute and clear plain text display buffer.
        this.loginResponseDTO = newLoginResponseDTO;
        this.displayMessage = "";
    }

    /**
     * Builds the complete output with StringBuilder and prints once to console.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Format structured response DTO or fall back to plain display message.
        if (this.loginResponseDTO != null) {
            outputBuilder.append(this.loginResponseDTO.getStatusMessage());

            if (this.loginResponseDTO.isLoginSuccess()) {
                outputBuilder.append("\n");
                outputBuilder.append(this.loginResponseDTO.getAccountLabel());
                outputBuilder.append(this.loginResponseDTO.getAccountNumber());
                outputBuilder.append("\n");
                outputBuilder.append(this.loginResponseDTO.getSessionCountLabel());
                outputBuilder.append(this.loginResponseDTO.getTotalSessionCount());
            }
        } else {
            outputBuilder.append(this.displayMessage);
        }

        // Print the assembled output exactly once per workflow.
        System.out.println(outputBuilder.toString());
    }
}
