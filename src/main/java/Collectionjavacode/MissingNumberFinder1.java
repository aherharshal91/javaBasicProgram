package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

public class MissingNumberFinder1 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(5);
        numbers.add(7);
        numbers.add(6);
        numbers.add(3);
        numbers.add(10);


        int missingNumber = findMissingNumber(numbers);


        System.out.println("Missing number from the range [1-10]: " + missingNumber);
    }


    private static int findMissingNumber(List<Integer> numbers) {
        List<Integer> numberList = new ArrayList<>();
        for (int number : numbers) {
            numberList.add(number);
        }


        for (int i = 1; i <= 10; i++) {
            if (!numberList.contains(i)) {
                return i;
            }
        }


        throw new IllegalArgumentException("No missing number found in the range [1-10].");
    }

}
// In this program, we define an ArrayList called numbers with the given input values.
//To find the missing number from the range [1-10],
// we create another ArrayList called numberList and add all the numbers from the input ArrayList to it.
//We then iterate through the numbers from 1 to 10 using a for loop. For each number,
// we check if it is present in the numberList using the contains() method. If it is not present, we return the missing number.
//If no missing number is found, we throw an IllegalArgumentException.
//Finally, we print the missing number.
//The output will be:
//Copy code
//Missing number from the range [1-10]: 4
//since the program finds the missing number from the range [1-10] in the given ArrayList [1, 6, 2, 5, 7, 6, 3, 10], which is 4.
