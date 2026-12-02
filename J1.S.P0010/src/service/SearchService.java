package service;

import constants.Constants;
import dto.SearchRequestDTO;
import dto.SearchResponseDTO;
import java.util.Random;
import repository.IArrayRepository;

public class SearchService implements ISearchService {

    private final IArrayRepository arrayRepository;

    /**
     * Constructs SearchService with an injected repository dependency.
     */
    public SearchService(IArrayRepository newArrayRepository) {
        // Store repository reference to decouple search logic from storage.
        this.arrayRepository = newArrayRepository;
    }

    /**
     * Generates a random array, saves it to repository, searches, and builds response DTO.
     */
    @Override
    public SearchResponseDTO processSearch(SearchRequestDTO requestDto) {
        int [] generatedArray = new int [0];
        int [] storedArray = new int [0];
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Generate random array and persist it through the repository.
        generatedArray = this.generateRandomArray(requestDto.getArraySize());
        this.arrayRepository.saveNumberArray(generatedArray);

        // Retrieve stored array and perform Linear Search.
        storedArray = this.arrayRepository.findNumberArray();
        foundIndex = this.findFirstIndex(storedArray, requestDto.getSearchValue());

        return new SearchResponseDTO(
                storedArray,
                requestDto.getSearchValue(),
                foundIndex
        );
    }

    /**
     * Generates an array of random integers in [MIN_RANDOM_VALUE, arraySize].
     */
    @Override
    public int [] generateRandomArray(int arraySize) {
        int [] generatedArray = new int [arraySize];
        Random randomGenerator = new Random();
        int randomBound = 0;

        // Calculate inclusive random bound.
        randomBound = (arraySize - Constants.MIN_RANDOM_VALUE) + 1;

        // Populate every index with a random integer.
        for (int index = 0; index < arraySize; index++) {
            generatedArray[index] = randomGenerator.nextInt(randomBound)
                    + Constants.MIN_RANDOM_VALUE;
        }

        return generatedArray;
    }

    /**
     * Performs Linear Search and returns the first matching index or -1.
     */
    @Override
    public int findFirstIndex(int [] sourceArray, int targetValue) {
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Scan array sequentially from start to end.
        for (int index = 0; index < sourceArray.length; index++) {

            // Stop at the first matching element.
            if (sourceArray[index] == targetValue) {
                foundIndex = index;
                break;
            }
        }

        return foundIndex;
    }
}
