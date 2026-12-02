package service;

import dto.SearchRequestDTO;
import dto.SearchResponseDTO;

public interface ISearchService {

    /**
     * Generates, stores, and linearly searches an integer array, returning result DTO.
     */
    SearchResponseDTO processSearch(SearchRequestDTO requestDto);

    /**
     * Generates an array of random integers in [MIN_RANDOM_VALUE, arraySize].
     */
    int [] generateRandomArray(int arraySize);

    /**
     * Performs Linear Search and returns the first matching index or -1.
     */
    int findFirstIndex(int [] sourceArray, int targetValue);
}
