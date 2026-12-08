package view;

import constants.Constants;
import constants.Message;
import dto.SearchResponseDTO;

public class SearchView {

    private SearchResponseDTO responseDto = null;

    // Khoi tao SearchView mac dinh
    public SearchView() {
    }

    // Nhan ket qua tim kiem tu Controller qua setter
    public void setResponseDto(SearchResponseDTO newResponseDto) {
        this.responseDto = newResponseDto;
    }

    // Ghep mang va ket qua tim kiem bang StringBuilder roi in 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();
        int [] resultArray = this.responseDto.getNumberArray();

        builder.append(Message.ARRAY_PREFIX);

        // Ghep tung phan tu cua mang ngan cach boi dau phay
        for (int index = 0; index < resultArray.length; index++) {
            builder.append(resultArray[index]);

            // Them dau phay giua cac phan tu lien ke
            if (index < (resultArray.length - 1)) {
                builder.append(Message.ARRAY_SEPARATOR);
            }
        }

        builder.append(Message.ARRAY_SUFFIX).append("\n");

        // Ghep dong thong bao vi tri tim thay hoac khong tim thay
        if (this.responseDto.getFoundIndex() != Constants.NOT_FOUND_INDEX) {
            builder.append(String.format(
                    Message.FOUND_FORMAT,
                    this.responseDto.getSearchValue(),
                    this.responseDto.getFoundIndex()
            ));
        } else {
            // Ghep thong bao khong tim thay phan tu trong mang
            builder.append(String.format(
                    Message.NOT_FOUND_FORMAT,
                    this.responseDto.getSearchValue()
            ));
        }

        System.out.println(builder.toString());
    }
}
