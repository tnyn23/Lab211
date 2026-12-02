package view;

import constants.Message;
import dto.ShapeResponseDTO;
import java.util.ArrayList;
import java.util.List;

public class ShapeView {

    private List<ShapeResponseDTO> shapeResponseList;
    private String statusMessage;

    /**
     * Constructs a ShapeView with empty output state.
     */
    public ShapeView() {
        // Initialize view state attributes to safe non-null defaults.
        this.shapeResponseList = new ArrayList<>();
        this.statusMessage = "";
    }

    /**
     * Sets the list of shape response DTOs to be rendered.
     */
    public void setShapeResponseList(List<ShapeResponseDTO> newShapeResponseList) {
        // Copy incoming list or fall back to empty list if null.
        if (newShapeResponseList == null) {
            this.shapeResponseList = new ArrayList<>();
        } else {
            this.shapeResponseList = new ArrayList<>(newShapeResponseList);
        }
    }

    /**
     * Sets the status or error message to be rendered.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Normalize null status message to empty string.
        if (newStatusMessage == null) {
            this.statusMessage = "";
        } else {
            this.statusMessage = newStatusMessage;
        }
    }

    /**
     * Renders the prepared shape details and status message once to the console.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();
        int totalShapes = 0;

        totalShapes = this.shapeResponseList.size();

        // Build either formatted shape details or an empty/error notice.
        if (totalShapes == 0) {
            if (this.statusMessage.isEmpty()) {
                outputBuilder.append(Message.INFO_NO_SHAPES);
            } else {
                outputBuilder.append(this.statusMessage);
            }
        } else {
            // Append each shape's formatted details block in order.
            for (int index = 0; index < totalShapes; index++) {
                ShapeResponseDTO currentResponse = this.shapeResponseList.get(index);
                outputBuilder.append(currentResponse.getDetails());

                if (index < (totalShapes - 1)) {
                    outputBuilder.append("\n");
                }
            }

            // Append optional status message after all shape details.
            if (!this.statusMessage.isEmpty()) {
                outputBuilder.append("\n");
                outputBuilder.append(this.statusMessage);
            }
        }

        // Output the complete view content in a single console call.
        System.out.println(outputBuilder.toString());
    }
}
