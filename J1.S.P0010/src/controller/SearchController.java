package controller;

import constants.Constants;
import constants.Message;
import dto.SearchDto;
import model.ArrayEntity;
import service.SearchService;
import view.SearchView;

public class SearchController {

    private final SearchService searchService = new SearchService();
    private final SearchView searchView = new SearchView();

    /**
     * Runs array generation, Linear Search, and single-pass view rendering.
     */
    public void processLinearSearch(SearchDto inputDto) {
        ArrayEntity arrayEntity = new ArrayEntity();
        StringBuilder outputBuilder = new StringBuilder();
        int [] generatedArray = null;
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Generate random array and store it inside the model entity.
        generatedArray = this.searchService.generateRandomArray(inputDto.getArraySize());
        arrayEntity.setNumberArray(generatedArray);

        // Execute Linear Search for the requested value.
        foundIndex = this.searchService.findFirstIndex(
                arrayEntity.getNumberArray(),
                inputDto.getSearchValue()
        );

        // Build array display line using StringBuilder.
        outputBuilder.append(Message.LABEL_ARRAY);
        outputBuilder.append(this.searchService.formatArray(arrayEntity.getNumberArray()));
        outputBuilder.append("\n");

        // Append search result message depending on whether value was found.
        if (foundIndex == Constants.NOT_FOUND_INDEX) {
            outputBuilder.append(Message.RESULT_NOT_FOUND);
        } else {
            outputBuilder.append(Message.RESULT_FOUND_PREFIX);
            outputBuilder.append(inputDto.getSearchValue());
            outputBuilder.append(Message.RESULT_FOUND_AT_INDEX);
            outputBuilder.append(foundIndex);
        }

        // Pass result to view attribute and render exactly once.
        this.searchView.setDisplayContent(outputBuilder.toString());
        this.searchView.render();
    }
}
