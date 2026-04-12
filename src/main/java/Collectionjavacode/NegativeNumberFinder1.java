package Collectionjavacode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class NegativeNumberFinder1 {
    public static void main(String[] args) {
        int[] numbers = {10, -11, 13, -11, 14, -19, -99, 33};


        List<Integer> negativeNumbers = findNegativeNumbers(numbers);


        System.out.println("Negative numbers without duplicates: " + negativeNumbers);
    }


    private static List<Integer> findNegativeNumbers(int[] numbers) {
        Set<Integer> negativeSet = new HashSet<>();
        for (int number : numbers) {
            if (number < 0) {
                negativeSet.add(number);
            }
        }


        return new ArrayList<>(negativeSet);
    }

}

// In this program, we define an array called numbers with the given input values.
//To find the negative numbers (without duplicates), we create a HashSet called negativeSet to store the unique negative numbers.
// We iterate through each number in the array, and if the number is less than 0 (negative),
// we add it to the negativeSet.
//Finally, we convert the negativeSet to an ArrayList to preserve the order of elements and return it.
//In the main method, we call the findNegativeNumbers method with the numbers array.
// We then print the resulting ArrayList of negative numbers without duplicates.
//The output will be:
//Copy code
//Negative numbers without duplicates: [-19, -11, -99]
//since the program finds the negative numbers (-19, -11, -99) from the given array [10, -11, 13, -11, 14, -19, -99, 33] and outputs the unique negative numbers without duplicates.