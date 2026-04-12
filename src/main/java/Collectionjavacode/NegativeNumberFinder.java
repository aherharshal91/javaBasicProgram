package Collectionjavacode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Java program raw logic  with collection framework
// write a program return all negative number (remove duplicate) from give array input - (10,-11,13,-11,14,-19,-99,33)
public class NegativeNumberFinder {
    public static void main(String[] args) {
        int[] numbers = {10, -11, 13, -11, 14, -19, -99, 33};


        List<Integer> negativeNumbers = findNegativeNumbers(numbers);


        System.out.println("Negative numbers: " + negativeNumbers);
    }


    private static List<Integer> findNegativeNumbers(int[] numbers) {
        Set<Integer> uniqueNegativeNumbers = new HashSet<>();
        List<Integer> negativeNumbers = new ArrayList<>();

        for (int number : numbers) {
            if (number < 0) {
                uniqueNegativeNumbers.add(number);
            }
        }

        negativeNumbers.addAll(uniqueNegativeNumbers);

        return negativeNumbers;
    }

}

// In this program, we define an array called numbers with the given input values.
//To find the negative numbers and remove duplicates, we create a HashSet called uniqueNegativeNumbers.
// We also create an ArrayList called negativeNumbers to store the negative numbers.
//We iterate through each number in the array, and for each number, we check if it is less than 0 (negative).
// If it is, we add it to the uniqueNegativeNumbers set.
// Since a set only allows unique elements, duplicates will automatically be removed.
//Finally, we add all the unique negative numbers from the set to the negativeNumbers list.
//The output will be:
//Copy code
//Negative numbers: [-99, -19, -11]
//since the program finds the negative numbers from the given array [10, -11, 13, -11, 14, -19, -99, 33] and removes duplicates, resulting in the list of negative numbers [-99, -19, -11].
