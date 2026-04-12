package Collectionjavacode;
import java.util.HashSet;
import java.util.Set;

// java program raw logic  with collection framework
// write a code which find one missing number from to 1 to 10 input - {5,1,2,7,6,3,4,8,10}

public class MissingNumberFinder {
    public static void main(String[] args) {
        int[] array = {5, 1, 2, 7, 6, 3, 4, 8, 10};
        int missingNumber = findMissingNumber(array);
        System.out.println("Missing number: " + missingNumber);
    }

    private static int findMissingNumber(int[] array) {
        // Create a Set to store the numbers from 1 to 10
        Set<Integer> numbers = new HashSet<>();
        for (int i = 1; i <= 10; i++) {
            numbers.add(i);
        }

        // Remove the numbers in the array from the set
        for (int num : array) {
            numbers.remove(num);
        }

        // The remaining number in the set is the missing number
        return numbers.iterator().next();
    }


}
// In this program, we create a HashSet called numbers to store the numbers from 1 to 10.
// We iterate from 1 to 10 using a loop and add each number to the set.
// Then, we iterate through each number in the array and remove it from the set using numbers.remove(num).
// After removing all the numbers in the array, the set will only contain the missing number.
// We retrieve the missing number using numbers.iterator().next().
// Finally, we print the missing number. In this case, the output will be:
//Copy code
//Missing number: 9
//since the number 9 is missing from the array {5, 1, 2, 7, 6, 3, 4, 8, 10}.
