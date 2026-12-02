package controller;

import constants.Message;
import dto.DoctorDto;
import exception.DoctorException;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Doctor;
import service.DoctorService;
import service.IDoctorService;
import view.DoctorView;

public class DoctorController {

    private final Map<String, Doctor> doctorMap = new LinkedHashMap<>();
    private final IDoctorService doctorService = new DoctorService();
    private final DoctorView doctorView = new DoctorView();

    /**
     * Displays the main menu once via DoctorView.
     */
    public void showMainMenu() {
        // Assign menu text to view attribute and render once.
        this.doctorView.setDisplayContent(Message.MAIN_MENU);
        this.doctorView.render();
    }

    /**
     * Checks whether a doctor code currently exists in doctorMap.
     */
    public boolean existsByCode(String targetCode) {
        // Delegate existence check to service layer.
        return this.doctorService.existsByCode(this.doctorMap, targetCode);
    }

    /**
     * Processes adding a new doctor and renders outcome once.
     */
    public void handleAddDoctor(DoctorDto inputDto) {
        String outputText = "";

        // Delegate add logic to service and capture status message.
        try {
            this.doctorService.addDoctor(this.doctorMap, inputDto);
            outputText = Message.SUCCESS_ADD;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Send output via view attribute and render once.
        this.doctorView.setDisplayContent(outputText);
        this.doctorView.render();
    }

    /**
     * Processes updating an existing doctor and renders outcome once.
     */
    public void handleUpdateDoctor(DoctorDto inputDto) {
        String outputText = "";

        // Delegate update logic to service and capture status message.
        try {
            this.doctorService.updateDoctor(this.doctorMap, inputDto);
            outputText = Message.SUCCESS_UPDATE;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Send output via view attribute and render once.
        this.doctorView.setDisplayContent(outputText);
        this.doctorView.render();
    }

    /**
     * Processes deleting a doctor by code and renders outcome once.
     */
    public void handleDeleteDoctor(DoctorDto inputDto) {
        String outputText = "";

        // Delegate delete logic to service and capture status message.
        try {
            this.doctorService.deleteDoctor(this.doctorMap, inputDto.getCode());
            outputText = Message.SUCCESS_DELETE;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Send output via view attribute and render once.
        this.doctorView.setDisplayContent(outputText);
        this.doctorView.render();
    }

    /**
     * Searches doctors matching keyword and renders the result table once.
     */
    public void handleSearchDoctor(DoctorDto inputDto) {
        StringBuilder outputBuilder = new StringBuilder();
        Map<String, Doctor> matchedDoctorMap = null;

        // Execute search and format matched doctors using StringBuilder.
        try {
            matchedDoctorMap = this.doctorService.searchDoctor(
                    this.doctorMap,
                    inputDto.getSearchText()
            );

            if (matchedDoctorMap.isEmpty()) {
                outputBuilder.append(Message.INFO_NO_RESULT);
            } else {
                outputBuilder.append(Message.TABLE_HEADER);

                for (Doctor currentDoctor : matchedDoctorMap.values()) {
                    outputBuilder.append("\n");
                    outputBuilder.append(currentDoctor.toString());
                }
            }
        } catch (DoctorException ex) {
            outputBuilder.append(ex.getMessage());
        }

        // Pass formatted table to view attribute and render exactly once.
        this.doctorView.setDisplayContent(outputBuilder.toString());
        this.doctorView.render();
    }
}
