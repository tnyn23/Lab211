package service;

import dto.SearchRequestDTO;
import dto.SearchResponseDTO;

public interface ISearchService {

    /**
     * Sinh mang, luu tru va tim kiem tuyen tinh, tra ve response DTO.
     */
    SearchResponseDTO processSearch(SearchRequestDTO requestDto);

    /**
     * Sinh mang so nguyen ngau nhien trong khoang [MIN_RANDOM_VALUE, arraySize].
     */
    int [] generateRandomArray(int arraySize);

    /**
     * Thuc hien Linear Search va tra ve chi so khop dau tien hoac -1.
     */
    int findFirstIndex(int [] sourceArray, int targetValue);
}
