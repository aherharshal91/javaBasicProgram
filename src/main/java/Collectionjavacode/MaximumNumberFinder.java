package Collectionjavacode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// java program raw logic  with collection framework
// write a program to find maximum number of array input {5,1,2,7,6,3,4,9} output 9
public class MaximumNumberFinder {
    public static void main(String[] args) {
        Integer[] input = {5, 1, 2, 7, 6, 3, 4, 9};
        findMaximumNumber(input);
    }

    private static void findMaximumNumber(Integer[] input) {
        // Convert the array to a List
        List<Integer> numbers = Arrays.asList(input);

        // Use the Collections class to find the maximum number
        Integer maximumNumber = Collections.max(numbers);

        // Print the maximum number
        System.out.println("Maximum number: " + maximumNumber);
    }

}
// This program takes an array of integers as input and converts it to a List using Arrays.asList().
// Then, it uses the Collections.max() method to find the maximum number in the list.
// Finally, it prints the maximum number. In this case, the output will be "Maximum number: 9" since 9 is the largest number in the input array.

