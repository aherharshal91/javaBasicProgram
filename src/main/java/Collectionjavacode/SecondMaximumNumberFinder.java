package Collectionjavacode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// java program raw logic  with collection framework
//  write a program to find 2nd maximum number of array input {15,20,2,7,6,3,4,9 } output 15
public class SecondMaximumNumberFinder {
    public static void main(String[] args) {
        Integer[] array = {15, 20, 2, 7, 6, 3, 4, 9};
        findSecondMaximumNumber(array);
    }

    private static void findSecondMaximumNumber(Integer[] array) {
        // Convert the array to a list
        List<Integer> list = Arrays.asList(array);

        // Use the Collections class to find the maximum number
        Integer maxNumber = Collections.max(list);

        // Remove the maximum number from the list
        list.remove(maxNumber);

        // Find the second maximum number
        Integer secondMaxNumber = Collections.max(list);

        System.out.println("Second maximum number: " + secondMaxNumber);
    }


}

// In this program, we convert the input array to a list using Arrays.asList(array).
// Then, we use the Collections.max(list) method to find the maximum number in the list.
// We remove the maximum number from the list using list.remove(maxNumber).
// Finally, we find the second maximum number using Collections.max(list) again.
// The output will be "Second maximum number: 15" since 15 is the second largest number in the array {15, 20, 2, 7, 6, 3, 4, 9}.
