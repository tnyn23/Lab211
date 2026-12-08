package service;

import constants.Constants;
import dto.SearchRequestDTO;
import dto.SearchResponseDTO;
import java.util.Random;
import repository.ArrayRepository;
import repository.IArrayRepository;

public class SearchService {

    // Phu thuoc vao interface IArrayRepository (D trong SOLID)
    private final IArrayRepository arrayRepository;

    // Khoi tao SearchService voi ArrayRepository mac dinh
    public SearchService() {
        this.arrayRepository = new ArrayRepository();
    }

    // Sinh mang ngau nhien, luu vao repository va thuc hien Linear Search
    public SearchResponseDTO executeSearch(SearchRequestDTO dto) {
        int [] generatedArray = this.generateArray(dto.getArraySize());
        int [] storedArray = null;
        int foundIndex = Constants.NOT_FOUND_INDEX;

        this.arrayRepository.save(generatedArray);
        storedArray = this.arrayRepository.findArray();
        foundIndex = this.linearSearch(storedArray, dto.getSearchValue());

        return new SearchResponseDTO(
                storedArray,
                dto.getSearchValue(),
                foundIndex
        );
    }

    // Sinh mang so nguyen ngau nhien trong pham vi [0, size - 1]
    private int [] generateArray(int size) {
        int [] randomArray = new int [size];
        Random random = new Random();

        // Gan gia tri ngau nhien cho tung phan tu trong mang
        for (int index = 0; index < size; index++) {
            randomArray[index] = random.nextInt(size);
        }

        return randomArray;
    }

    // Tim kiem tuyen tinh vi tri xuat hien dau tien cua target
    private int linearSearch(int [] sourceArray, int target) {
        // Duyet tuan tu tung phan tu tu dau den cuoi mang
        for (int index = 0; index < sourceArray.length; index++) {

            // Tra ve chi so ngay khi gap phan tu bang target
            if (sourceArray[index] == target) {
                return index;
            }
        }

        return Constants.NOT_FOUND_INDEX;
    }
}
