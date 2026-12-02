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
     * Khoi tao DoctorController voi Repository, Service va View mac dinh.
     */
    public DoctorController() {
        this(new DoctorService(new DoctorRepository()), new DoctorView());
    }

    /**
     * Khoi tao DoctorController voi Service va View duoc truyen vao.
     */
    public DoctorController(IDoctorService newDoctorService, DoctorView newDoctorView) {
        // Luu tham chieu service va view duoc truyen vao.
        this.doctorService = newDoctorService;
        this.doctorView = newDoctorView;
    }

    /**
     * Xu ly them bac si moi va hien thi ket qua mot lan duy nhat.
     */
    public void handleAddDoctor(DoctorRequestDTO requestDto) {
        String outputText = "";

        // Goi service xu ly them bac si va lay thong bao ket qua.
        try {
            this.doctorService.addDoctor(requestDto);
            outputText = Message.SUCCESS_ADD;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Truyen ket qua qua thuoc tinh cua view va hien thi dung mot lan.
        this.doctorView.setDoctorResponseMap(null);
        this.doctorView.setStatusMessage(outputText);
        this.doctorView.render();
    }

    /**
     * Xu ly cap nhat bac si hien co va hien thi ket qua mot lan duy nhat.
     */
    public void handleUpdateDoctor(DoctorRequestDTO requestDto) {
        String outputText = "";

        // Goi service xu ly cap nhat bac si va lay thong bao ket qua.
        try {
            this.doctorService.updateDoctor(requestDto);
            outputText = Message.SUCCESS_UPDATE;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Truyen ket qua qua thuoc tinh cua view va hien thi dung mot lan.
        this.doctorView.setDoctorResponseMap(null);
        this.doctorView.setStatusMessage(outputText);
        this.doctorView.render();
    }

    /**
     * Xu ly xoa bac si theo ma va hien thi ket qua mot lan duy nhat.
     */
    public void handleDeleteDoctor(DoctorRequestDTO requestDto) {
        String outputText = "";

        // Goi service xu ly xoa bac si va lay thong bao ket qua.
        try {
            this.doctorService.deleteDoctor(requestDto.getCode());
            outputText = Message.SUCCESS_DELETE;
        } catch (DoctorException ex) {
            outputText = ex.getMessage();
        }

        // Truyen ket qua qua thuoc tinh cua view va hien thi dung mot lan.
        this.doctorView.setDoctorResponseMap(null);
        this.doctorView.setStatusMessage(outputText);
        this.doctorView.render();
    }

    /**
     * Tim kiem bac si theo tu khoa va hien thi bang ket qua mot lan duy nhat.
     */
    public void handleSearchDoctor(DoctorRequestDTO requestDto) {
        Map<String, DoctorResponseDTO> matchedDoctorMap = null;
        String errorMessage = "";

        // Thuc hien tim kiem va nhan map response DTO tu service.
        try {
            matchedDoctorMap = this.doctorService.searchDoctor(
                    requestDto.getSearchText()
            );
        } catch (DoctorException ex) {
            errorMessage = ex.getMessage();
        }

        // Truyen du lieu ket qua vao thuoc tinh cua view va hien thi dung mot lan.
        this.doctorView.setDoctorResponseMap(matchedDoctorMap);
        this.doctorView.setStatusMessage(errorMessage);
        this.doctorView.render();
    }
}
