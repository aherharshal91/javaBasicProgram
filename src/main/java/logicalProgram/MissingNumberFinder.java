package logicalProgram;
// java program raw logic write a code which find one missing number from to 1 to 10 input - {5,1,2,7,6,3,4,8,10}
import java.util.Arrays;

public class MissingNumberFinder {

    public static void main(String[] args) {
        int[] numbers = {5, 1, 2, 7, 6, 3, 4, 8, 10};
        int missingNumber = findMissingNumber(numbers, 10);
        System.out.println("The missing number is: " + missingNumber);
    }

    public static int findMissingNumber(int[] numbers, int totalCount) {
        // Calculate the expected sum of numbers from 1 to totalCount
        int expectedSum = totalCount * (totalCount + 1) / 2;

        // Calculate the actual sum of the given numbers
        int actualSum = Arrays.stream(numbers).sum();

        // The missing number is the difference between the expected sum and the actual sum
        return expectedSum - actualSum;
    }
}
