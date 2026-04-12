package Collectionjavacode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class LargestSmallestNumberFinder {

    public static void main(String[] args) {
        Integer[] array = {5, 8, 1, 2, 4, 3};
        findLargestAndSmallestNumbers(array);
    }

    private static void findLargestAndSmallestNumbers(Integer[] array) {
        // Convert the array to a list
        List<Integer> list = Arrays.asList(array);

        // Use the Collections class to find the largest and smallest numbers
        Integer largestNumber = Collections.max(list);
        Integer smallestNumber = Collections.min(list);

        System.out.println("Largest number: " + largestNumber);
        System.out.println("Smallest number: " + smallestNumber);
    }

}

// In this program, we convert the input array to a list using Arrays.asList(array).
// Then, we use the Collections.max(list) and Collections.min(list) methods
// to find the largest and smallest numbers in the list, respectively.
// Finally, we print the largest and smallest numbers found. In this case, the output will be:
//Copy code
//Largest number: 8
//Smallest number: 1
