package Collectionjavacode;
import java.util.Arrays;

// Java program raw logic  with collection framework
// write a program to find 2nd largest number from given array input - {15,16,52,89,93,20,87,42}
public class SecondLargestNumberFinder2 {
    public static void main(String[] args) {
        int[] numbers = {15, 16, 52, 89, 93, 20, 87, 42};


        int secondLargest = findSecondLargest(numbers);


        System.out.println("Second largest number: " + secondLargest);
    }


    private static int findSecondLargest(int[] numbers) {
        Arrays.sort(numbers);


        if (numbers.length >= 2) {
            return numbers[numbers.length - 2];
        } else {
            throw new IllegalArgumentException("Array has less than 2 elements.");
        }
    }

}

// In this program, we define an array called numbers with the given input values.
//To find the second largest number, we first sort the numbers array in ascending order using the Arrays.sort() method from the java.util package.
//If the length of the sorted numbers array is greater than or equal to 2, we return the second last element from the array, which represents the second largest number.
//If the array has less than 2 elements, we throw an IllegalArgumentException.
//Finally, we print the second largest number.
//The output will be:
//Copy code
//Second largest number: 89
//since the program finds the second largest number from the given array [15, 16, 52, 89, 93, 20, 87, 42], which is 89.