package logicalProgram;
// Java program raw logic write a program remove all zero from arraylist input - {0,22,35,89,0,16,64,0,82,0,12,0}
import java.util.ArrayList;
import java.util.Arrays;

public class RemoveZeros {

    public static void main(String[] args) {
        // Initialize the ArrayList with the given input
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(0, 22, 35, 89, 0, 16, 64, 0, 82, 0, 12, 0));

        // Remove all zeros from the ArrayList
        numbers.removeIf(number -> number == 0);

        // Print the modified ArrayList
        System.out.println("ArrayList after removing zeros: " + numbers);
    }
}
