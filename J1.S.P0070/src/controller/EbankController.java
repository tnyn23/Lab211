package controller;

import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import exception.EbankBusinessException;
import repository.EbankRepository;
import service.EbankService;
import service.IEbankService;
import view.EbankView;

public class EbankController {

    private final IEbankService ebankService;
    private final EbankView ebankView;

    /**
     * Constructs EbankController with default repository, service, and view.
     */
    public EbankController() {
        // Wire default dependencies so Main stays decoupled from lower layers.
        this(new EbankService(new EbankRepository()), new EbankView());
    }

    /**
     * Constructs EbankController with injected service and view dependencies.
     */
    public EbankController(IEbankService newEbankService, EbankView newEbankView) {
        // Store injected service and view instances for dependency injection.
        this.ebankService = newEbankService;
        this.ebankView = newEbankView;
    }

    /**
     * Handles a single login workflow and renders the outcome once.
     */
    public void handleLogin(LoginRequestDTO requestDTO) {
        LoginResponseDTO responseDTO = null;

        // Delegate authentication to service and pass outcome DTO/message to view.
        try {
            responseDTO = this.ebankService.authenticate(requestDTO);
            this.ebankView.setLoginResponseDTO(responseDTO);
        } catch (EbankBusinessException ex) {
            this.ebankView.setDisplayMessage(ex.getMessage());
        }

        // Render view exactly once at the end of the login workflow.
        this.ebankView.render();
    }
}
