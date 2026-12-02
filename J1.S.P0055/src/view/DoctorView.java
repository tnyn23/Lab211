package view;

import constants.Message;
import dto.DoctorResponseDTO;
import java.util.Map;

public class DoctorView {

    private Map<String, DoctorResponseDTO> doctorResponseMap = null;
    private String statusMessage = "";

    /**
     * Sets the map of doctor response DTOs to be rendered by the view.
     */
    public void setDoctorResponseMap(Map<String, DoctorResponseDTO> newDoctorResponseMap) {
        // Store doctor response map via class attribute rather than render param.
        this.doctorResponseMap = newDoctorResponseMap;
    }

    /**
     * Sets the status or error message to be rendered by the view.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Store status message via class attribute rather than render param.
        this.statusMessage = newStatusMessage;
    }

    /**
     * Builds the complete output with StringBuilder and renders once to console.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Render status message when present, otherwise render doctor result table.
        if ((this.statusMessage != null) && !this.statusMessage.isEmpty()) {
            outputBuilder.append(this.statusMessage);
        } else if ((this.doctorResponseMap == null) || this.doctorResponseMap.isEmpty()) {
            outputBuilder.append(Message.INFO_NO_RESULT);
        } else {
            outputBuilder.append(Message.TABLE_HEADER);

            // Append each matched doctor response row separated by newline.
            for (DoctorResponseDTO currentDoctor : this.doctorResponseMap.values()) {
                outputBuilder.append("\n");
                outputBuilder.append(currentDoctor.toString());
            }
        }

        // Print the complete view output exactly once.
        System.out.println(outputBuilder.toString());
    }
}
