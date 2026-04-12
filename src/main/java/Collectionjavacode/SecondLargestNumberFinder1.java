package Collectionjavacode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

public class SecondLargestNumberFinder1 {
    public static void main(String[] args) {
        int[] numbers = {15, 16, 52, 89, 93, 20, 87, 42};


        int secondLargest = findSecondLargest(numbers);


        System.out.println("Second largest number: " + secondLargest);
    }


    private static int findSecondLargest(int[] numbers) {
        TreeSet<Integer> treeSet = new TreeSet<>();
        for (int number : numbers) {
            treeSet.add(number);
        }


        List<Integer> sortedNumbers = new ArrayList<>(treeSet);


        if (sortedNumbers.size() >= 2) {
            return sortedNumbers.get(sortedNumbers.size() - 2);
        } else {
            throw new IllegalArgumentException("Array has less than 2 distinct numbers.");
        }
    }

}
