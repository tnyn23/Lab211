package view;

import constants.Constants;
import constants.Message;
import dto.SearchResponseDTO;

public class SearchView {

    private SearchResponseDTO responseDto = null;

    /**
     * Sets the search response DTO to be rendered by the view.
     */
    public void setResponseDto(SearchResponseDTO newResponseDto) {
        // Receive response DTO through class attribute instead of render param.
        this.responseDto = newResponseDto;
    }

    /**
     * Builds the complete search output with StringBuilder and renders once.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Guard against rendering before a response DTO is provided.
        if (this.responseDto == null) {
            return;
        }

        foundIndex = this.responseDto.getFoundIndex();

        // Build array display line using StringBuilder.
        outputBuilder.append(Message.LABEL_ARRAY);
        outputBuilder.append(this.formatArray(this.responseDto.getNumberArray()));
        outputBuilder.append("\n");

        // Append search result message depending on whether value was found.
        if (foundIndex == Constants.NOT_FOUND_INDEX) {
            outputBuilder.append(Message.RESULT_NOT_FOUND);
        } else {
            outputBuilder.append(Message.RESULT_FOUND_PREFIX);
            outputBuilder.append(this.responseDto.getSearchValue());
            outputBuilder.append(Message.RESULT_FOUND_AT_INDEX);
            outputBuilder.append(foundIndex);
        }

        // Print the complete output exactly once.
        System.out.println(outputBuilder.toString());
    }

    /**
     * Formats an integer array into a bracketed string using StringBuilder.
     */
    private String formatArray(int [] sourceArray) {
        StringBuilder resultBuilder = new StringBuilder();

        // Append opening bracket.
        resultBuilder.append("[");

        // Append elements separated by a comma and space.
        for (int index = 0; index < sourceArray.length; index++) {
            resultBuilder.append(sourceArray[index]);

            // Insert separator between adjacent elements.
            if (index < (sourceArray.length - 1)) {
                resultBuilder.append(", ");
            }
        }

        // Append closing bracket.
        resultBuilder.append("]");

        return resultBuilder.toString();
    }
}
