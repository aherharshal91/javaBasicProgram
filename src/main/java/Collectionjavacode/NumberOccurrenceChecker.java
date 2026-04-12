package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

// java program raw logic  with collection framework
// write a program find out given number occure more than one in an array list input - {1,6,2,9,3,10, 62,49,3,13,2,12,93,3} number to check 3
public class NumberOccurrenceChecker {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(9);
        numbers.add(3);
        numbers.add(10);
        numbers.add(62);
        numbers.add(49);
        numbers.add(3);
        numbers.add(13);
        numbers.add(2);
        numbers.add(12);
        numbers.add(93);
        numbers.add(3);


        int numberToCheck = 3;


        // Count the occurrences of the number in the list
        int occurrenceCount = 0;
        for (int number : numbers) {
            if (number == numberToCheck) {
                occurrenceCount++;
            }
        }


        // Check if the number occurs more than once
        boolean occursMoreThanOnce = occurrenceCount > 1;


        // Print the result
        if (occursMoreThanOnce) {
            System.out.println("The number " + numberToCheck + " occurs more than once in the list.");
        } else {
            System.out.println("The number " + numberToCheck + " does not occur more than once in the list.");
        }
    }

}

// In this program, we create an ArrayList called numbers and add some numbers to it.
//We define a number numberToCheck that we want to find if it occurs more than once in the list.
//We use a loop to iterate through each number in the list.
// For each number, we check if it is equal to the numberToCheck. If it is, we increment the occurrenceCount by 1.
//After counting the occurrences of the number in the list, we check if the occurrenceCount is greater than 1.
// If it is, it means the number occurs more than once in the list.
//Finally, we print the result indicating whether the number occurs more than once or not.
//The output will be:
//Copy code
//The number 3 occurs more than once in the list.
//since the program counts the occurrences of the number 3 in the list [1, 6, 2, 9, 3, 10, 62, 49, 3, 13, 2, 12, 93, 3] and finds that it occurs more than once.