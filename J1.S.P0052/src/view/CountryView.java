package view;

import constants.Constants;
import constants.Message;
import dto.CountryResponseDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CountryView {

    private List<CountryResponseDTO> countryResponseList;
    private String statusMessage;

    /**
     * Khoi tao CountryView voi trang thai hien thi rong.
     */
    public CountryView() {
        // Khoi tao cac truong hien thi voi gia tri khac null an toan.
        this.countryResponseList = new ArrayList<>();
        this.statusMessage = "";
    }

    /**
     * Gan danh sach CountryResponseDTO can hien thi.
     */
    public void setCountryResponseList(List<CountryResponseDTO> newCountryResponseList) {
        // Sao chep danh sach truyen vao hoac dat rong neu bi null.
        if (newCountryResponseList == null) {
            this.countryResponseList = new ArrayList<>();
        } else {
            this.countryResponseList = new ArrayList<>(newCountryResponseList);
        }
    }

    /**
     * Gan thong bao trang thai hoac phan hoi can hien thi.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Chuan hoa thong bao null thanh chuoi rong.
        if (newStatusMessage == null) {
            this.statusMessage = "";
        } else {
            this.statusMessage = newStatusMessage;
        }
    }

    /**
     * Dinh dang bang quoc gia hoac thong bao trang thai va in ra man hinh mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();
        String headerLine = "";

        // Tao bang khi co ban ghi quoc gia, nguoc lai hien thi thong bao trang thai.
        if (this.countryResponseList.isEmpty()) {
            outputBuilder.append(this.statusMessage);
        } else {
            headerLine = String.format(
                    Locale.US,
                    Constants.TABLE_HEADER_FORMAT,
                    Message.HEADER_CODE,
                    Message.HEADER_NAME,
                    Message.HEADER_TOTAL_AREA,
                    Message.HEADER_TERRAIN);
            outputBuilder.append(headerLine);

            // Noi tung dong du lieu da can cot cho moi DTO quoc gia.
            for (CountryResponseDTO currentCountry : this.countryResponseList) {
                String rowLine = String.format(
                        Locale.US,
                        Constants.TABLE_ROW_FORMAT,
                        currentCountry.getCountryCode(),
                        currentCountry.getCountryName(),
                        currentCountry.getTotalArea(),
                        currentCountry.getCountryTerrain());
                outputBuilder.append("\n");
                outputBuilder.append(rowLine);
            }

            // Noi them thong bao trang thai ben duoi bang neu co.
            if (!this.statusMessage.isEmpty()) {
                outputBuilder.append("\n");
                outputBuilder.append(this.statusMessage);
            }
        }

        // In toan bo ket qua trong mot lenh xuat console duy nhat.
        System.out.println(outputBuilder.toString());
    }
}
