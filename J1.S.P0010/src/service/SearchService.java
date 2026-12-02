package service;

import constants.Constants;
import dto.SearchRequestDTO;
import dto.SearchResponseDTO;
import java.util.Random;
import repository.IArrayRepository;

public class SearchService implements ISearchService {

    private final IArrayRepository arrayRepository;

    /**
     * Khoi tao SearchService voi repository duoc truyen vao.
     */
    public SearchService(IArrayRepository newArrayRepository) {
        // Luu tham chieu repository de tach logic tim kiem khoi tang luu tru.
        this.arrayRepository = newArrayRepository;
    }

    /**
     * Sinh mang ngau nhien, luu vao repository, tim kiem va tao response DTO.
     */
    @Override
    public SearchResponseDTO processSearch(SearchRequestDTO requestDto) {
        int [] generatedArray = new int [0];
        int [] storedArray = new int [0];
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Sinh mang ngau nhien va luu tru thong qua repository.
        generatedArray = this.generateRandomArray(requestDto.getArraySize());
        this.arrayRepository.saveNumberArray(generatedArray);

        // Lay mang da luu va thuc hien tim kiem tuyen tinh.
        storedArray = this.arrayRepository.findNumberArray();
        foundIndex = this.findFirstIndex(storedArray, requestDto.getSearchValue());

        return new SearchResponseDTO(
                storedArray,
                requestDto.getSearchValue(),
                foundIndex
        );
    }

    /**
     * Sinh mang so nguyen ngau nhien trong khoang [MIN_RANDOM_VALUE, arraySize].
     */
    @Override
    public int [] generateRandomArray(int arraySize) {
        int [] generatedArray = new int [arraySize];
        Random randomGenerator = new Random();
        int randomBound = 0;

        // Tinh gioi han sinh so ngau nhien bao gom ca hai dau mut.
        randomBound = (arraySize - Constants.MIN_RANDOM_VALUE) + 1;

        // Gan mot so nguyen ngau nhien cho tung vi tri trong mang.
        for (int index = 0; index < arraySize; index++) {
            generatedArray[index] = randomGenerator.nextInt(randomBound)
                    + Constants.MIN_RANDOM_VALUE;
        }

        return generatedArray;
    }

    /**
     * Thuc hien Linear Search va tra ve chi so khop dau tien hoac -1.
     */
    @Override
    public int findFirstIndex(int [] sourceArray, int targetValue) {
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Duyet mang tuan tu tu dau den cuoi.
        for (int index = 0; index < sourceArray.length; index++) {

            // Dung ngay tai phan tu khop dau tien.
            if (sourceArray[index] == targetValue) {
                foundIndex = index;
                break;
            }
        }

        return foundIndex;
    }
}
