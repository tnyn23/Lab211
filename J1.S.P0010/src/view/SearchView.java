package view;

import constants.Constants;
import constants.Message;
import dto.SearchResponseDTO;

public class SearchView {

    private SearchResponseDTO responseDto = null;

    /**
     * Gan SearchResponseDTO de view hien thi.
     */
    public void setResponseDto(SearchResponseDTO newResponseDto) {
        // Nhan response DTO qua thuoc tinh cua lop thay vi tham so render.
        this.responseDto = newResponseDto;
    }

    /**
     * Ghep toan bo ket qua tim kiem bang StringBuilder va in ra mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Khong hien thi neu chua co response DTO.
        if (this.responseDto == null) {
            return;
        }

        foundIndex = this.responseDto.getFoundIndex();

        // Tao dong hien thi mang bang StringBuilder.
        outputBuilder.append(Message.LABEL_ARRAY);
        outputBuilder.append(this.formatArray(this.responseDto.getNumberArray()));
        outputBuilder.append("\n");

        // Noi thong bao ket qua tuy theo co tim thay gia tri hay khong.
        if (foundIndex == Constants.NOT_FOUND_INDEX) {
            outputBuilder.append(Message.RESULT_NOT_FOUND);
        } else {
            outputBuilder.append(Message.RESULT_FOUND_PREFIX);
            outputBuilder.append(this.responseDto.getSearchValue());
            outputBuilder.append(Message.RESULT_FOUND_AT_INDEX);
            outputBuilder.append(foundIndex);
        }

        // In toan bo ket qua dung mot lan duy nhat.
        System.out.println(outputBuilder.toString());
    }

    /**
     * Dinh dang mang so nguyen thanh chuoi trong ngoac vuong bang StringBuilder.
     */
    private String formatArray(int [] sourceArray) {
        StringBuilder resultBuilder = new StringBuilder();

        // Them dau ngoac vuong mo.
        resultBuilder.append("[");

        // Noi cac phan tu ngan cach bang dau phay va khoang trang.
        for (int index = 0; index < sourceArray.length; index++) {
            resultBuilder.append(sourceArray[index]);

            // Chen dau ngan cach giua cac phan tu lien ke.
            if (index < (sourceArray.length - 1)) {
                resultBuilder.append(", ");
            }
        }

        // Them dau ngoac vuong dong.
        resultBuilder.append("]");

        return resultBuilder.toString();
    }
}
