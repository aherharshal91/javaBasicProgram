package Collectionjavacode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// java program raw logic  with collection framework
// write a program to find maximum number of array input {5,1,2,7,6,3,4,9} output 9
public class MaximumNumberFinder1 {

    public static void main(String[] args) {
        Integer[] array = {5, 1, 2, 7, 6, 3, 4, 9};
        findMaximumNumber(array);
    }

    private static void findMaximumNumber(Integer[] array) {
        // Convert the array to a list
        List<Integer> list = Arrays.asList(array);

        // Use the Collections class to find the maximum number
        Integer maxNumber = Collections.max(list);

        System.out.println("Maximum number: " + maxNumber);
    }

}
