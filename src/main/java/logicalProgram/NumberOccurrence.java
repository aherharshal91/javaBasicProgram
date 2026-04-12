package logicalProgram;

import java.util.ArrayList;
import java.util.Collections;

public class NumberOccurrence {

    public static void main(String[] args) {
        // Input array list
        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 1, 6, 2, 9, 3, 10, 62, 49, 3, 13, 2, 12, 93, 3);

        // Number to check
        int numberToCheck = 3;

        // Count occurrences of the number
        int occurrences = Collections.frequency(numbers, numberToCheck);

        // Check if the number occurs more than once
        if (occurrences > 1) {
            System.out.println("The number " + numberToCheck + " occurs more than once.");
        } else {
            System.out.println("The number " + numberToCheck + " does not occur more than once.");
        }
    }
}
