package logicalProgram;
// Java program raw logic write a program return all negative number (remove duplicate) from give array input - (10,-11,13,-11,14,-19,-99,33)
import java.util.HashSet;
import java.util.Set;

public class UniqueNegativeNumbers {

    public static void main(String[] args) {
        int[] numbers = {10, -11, 13, -11, 14, -19, -99, 33};
        Set<Integer> uniqueNegatives = new HashSet<>();

        for (int number : numbers) {
            if (number < 0) {
                uniqueNegatives.add(number);
            }
        }

        System.out.println("Unique negative numbers: " + uniqueNegatives);
    }
}
