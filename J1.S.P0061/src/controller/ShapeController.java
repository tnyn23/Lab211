package controller;

import constants.Message;
import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import exception.ShapeBusinessException;
import java.util.ArrayList;
import java.util.List;
import repository.ShapeRepository;
import service.IShapeService;
import service.ShapeService;
import view.ShapeView;

public class ShapeController {

    private final IShapeService shapeService;
    private final ShapeView shapeView;

    /**
     * Constructs a ShapeController with default service, repository, and view instances.
     */
    public ShapeController() {
        // Wire default service and view dependencies for standalone execution.
        this.shapeService = new ShapeService(new ShapeRepository());
        this.shapeView = new ShapeView();
    }

    /**
     * Constructs a ShapeController with injected service and view dependencies.
     */
    public ShapeController(IShapeService newShapeService, ShapeView newShapeView) {
        // Store externally provided service and view instances.
        this.shapeService = newShapeService;
        this.shapeView = newShapeView;
    }

    /**
     * Calculates all shape metrics from the request DTO and renders the result once.
     */
    public void handleCalculateShapes(ShapeRequestDTO inputDto) {
        List<ShapeResponseDTO> responseList = new ArrayList<>();
        String outcomeMessage = "";

        // Delegate shape calculation to service and capture any business rule violation.
        try {
            responseList = this.shapeService.calculateAllShapes(inputDto);
            outcomeMessage = Message.STATUS_CALCULATION_SUCCESS;
        } catch (ShapeBusinessException ex) {
            responseList = new ArrayList<>();
            outcomeMessage = ex.getMessage();
        }

        // Transfer response list and status text to view via setters and render once.
        this.shapeView.setShapeResponseList(responseList);
        this.shapeView.setStatusMessage(outcomeMessage);
        this.shapeView.render();
    }
}
