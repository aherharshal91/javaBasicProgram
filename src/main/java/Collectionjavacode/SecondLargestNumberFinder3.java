package Collectionjavacode;
import java.util.Arrays;


public class SecondLargestNumberFinder3 {
    public static void main(String[] args) {
        int[] numbers = {15, 16, 52, 89, 93, 20, 87, 42};


        int secondLargest = findSecondLargest(numbers);


        System.out.println("Second largest number: " + secondLargest);
    }


    private static int findSecondLargest(int[] numbers) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;


        for (int number : numbers) {
            if (number > max) {
                secondMax = max;
                max = number;
            } else if (number > secondMax && number != max) {
                secondMax = number;
            }
        }


        if (secondMax == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Array has less than 2 distinct numbers.");
        }


        return secondMax;
    }

}
