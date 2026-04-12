package logicalProgram;
// java program raw logic write a program to check given number present into array list or not input - {1,6,2,9,3,0,2,4} number to be check 5 and 9
import java.util.ArrayList;
import java.util.Arrays;

public class NumberCheck {

    public static void main(String[] args) {
        // Initialize the array list with the given numbers
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 6, 2, 9, 3, 0, 2, 4));

        // Numbers to check
        int[] numbersToCheck = {5, 9};

        // Check each number
        for (int number : numbersToCheck) {
            if (numbers.contains(number)) {
                System.out.println("Number " + number + " is present in the list.");
            } else {
                System.out.println("Number " + number + " is not present in the list.");
            }
        }
    }
}
