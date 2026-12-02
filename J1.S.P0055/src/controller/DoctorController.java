package controller;

import constants.Message;
import dto.DoctorRequestDTO;
import dto.DoctorResponseDTO;
import exception.DoctorException;
import java.util.Map;
import repository.DoctorRepository;
import service.DoctorService;
import service.IDoctorService;
import view.DoctorView;

public class DoctorController {

    private final IDoctorService doctorService;
    private final DoctorView doctorView;

    /**
     * Constructs DoctorController with default Repository, Service, and View.
     */
    public DoctorController() {
        this(new DoctorService(new DoctorRepository()), new DoctorView());
    }

    /**
     * Constructs DoctorController with injected Service and View dependencies.
     */
    public DoctorController(IDoctorService newDoctorService, DoctorView newDoctorView) {
        // Store injected service and view instances.
        this.doctorService = newDoctorService;
        this.doctorView = newDoctorView;
    }

    /**
     * Processes adding a new doctor and renders outcome once.
     */
    public void handleAddDoctor(DoctorRequestDTO requestDto) {
        String outputText = "";

        // Delegate add logic to service and capture status message.
        try {
            this.doctorService.addDoctor(requestDto);
            outputText = Message.SUCCESS_ADD;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Send output via view attributes and render exactly once.
        this.doctorView.setDoctorResponseMap(null);
        this.doctorView.setStatusMessage(outputText);
        this.doctorView.render();
    }

    /**
     * Processes updating an existing doctor and renders outcome once.
     */
    public void handleUpdateDoctor(DoctorRequestDTO requestDto) {
        String outputText = "";

        // Delegate update logic to service and capture status message.
        try {
            this.doctorService.updateDoctor(requestDto);
            outputText = Message.SUCCESS_UPDATE;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Send output via view attributes and render exactly once.
        this.doctorView.setDoctorResponseMap(null);
        this.doctorView.setStatusMessage(outputText);
        this.doctorView.render();
    }

    /**
     * Processes deleting a doctor by code and renders outcome once.
     */
    public void handleDeleteDoctor(DoctorRequestDTO requestDto) {
        String outputText = "";

        // Delegate delete logic to service and capture status message.
        try {
            this.doctorService.deleteDoctor(requestDto.getCode());
            outputText = Message.SUCCESS_DELETE;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Send output via view attributes and render exactly once.
        this.doctorView.setDoctorResponseMap(null);
        this.doctorView.setStatusMessage(outputText);
        this.doctorView.render();
    }

    /**
     * Searches doctors matching keyword and renders the result table once.
     */
    public void handleSearchDoctor(DoctorRequestDTO requestDto) {
        Map<String, DoctorResponseDTO> matchedDoctorMap = null;
        String errorMessage = "";

        // Execute search and retrieve response DTO map from service.
        try {
            matchedDoctorMap = this.doctorService.searchDoctor(
                    requestDto.getSearchText()
            );
        } catch (DoctorException ex) {
            errorMessage = ex.getMessage();
        }

        // Pass response data to view attributes and render exactly once.
        this.doctorView.setDoctorResponseMap(matchedDoctorMap);
        this.doctorView.setStatusMessage(errorMessage);
        this.doctorView.render();
    }
}
