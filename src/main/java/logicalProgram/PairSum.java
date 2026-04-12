package logicalProgram;

import java.util.HashSet;
import java.util.Set;

public class PairSum {

    public static void main(String[] args) {
        int[] numbers = {5, 1, 2, 7, 6, 3, 4, 9};
        int targetSum = 6;
        findPairs(numbers, targetSum);
    }

    public static void findPairs(int[] numbers, int targetSum) {
        Set<Integer> seenNumbers = new HashSet<>();
        for (int number : numbers) {
            int complement = targetSum - number;
            if (seenNumbers.contains(complement)) {
                System.out.println("Pair found: (" + complement + ", " + number + ")");
            }
            seenNumbers.add(number);
        }
    }
}
