package Collectionjavacode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class SecondMaximumNumberFinder1 {
    public static void main(String[] args) {
        Integer[] array = {15, 20, 2, 7, 6, 3, 4, 9};
        findSecondMaximumNumber(array);
    }

    private static void findSecondMaximumNumber(Integer[] array) {
        // Convert the array to a list
        List<Integer> list = Arrays.asList(array);

        // Sort the list in descending order
        Collections.sort(list, Collections.reverseOrder());

        // Get the second element from the sorted list
        Integer secondMaxNumber = list.get(1);

        System.out.println("Second maximum number: " + secondMaxNumber);
    }

}


