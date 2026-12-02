package service;

import constants.Constants;
import java.util.Random;

public class SearchService {

    /**
     * Generates an array of random integers in [MIN_RANDOM_VALUE, arraySize].
     */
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
    public int findFirstIndex(int [] sourceArray, int targetValue) {
        int foundIndex = Constants.NOT_FOUND_INDEX;

        // Scan array sequentially from start to end.
        for (int index = 0; index < sourceArray.length; index++) {
            if (sourceArray[index] == targetValue) {
                foundIndex = index;
                break;
            }
        }

        return foundIndex;
    }

    /**
     * Formats an integer array into a bracketed string using StringBuilder.
     */
    public String formatArray(int [] sourceArray) {
        StringBuilder resultBuilder = new StringBuilder();

        // Append opening bracket.
        resultBuilder.append("[");

        // Append elements separated by a comma and space.
        for (int index = 0; index < sourceArray.length; index++) {
            resultBuilder.append(sourceArray[index]);

            if (index < (sourceArray.length - 1)) {
                resultBuilder.append(", ");
            }
        }

        // Append closing bracket.
        resultBuilder.append("]");

        return resultBuilder.toString();
    }
}
