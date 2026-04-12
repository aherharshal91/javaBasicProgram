package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

public class FibonacciCalculator1 {
    public static void main(String[] args) {
        List<Integer> fibonacciNumbers = computeFibonacciNumbers(5);
        System.out.println("First five Fibonacci numbers: " + fibonacciNumbers);
    }

    private static List<Integer> computeFibonacciNumbers(int count) {
        List<Integer> fibonacciNumbers = new ArrayList<>();

        // Compute the first two Fibonacci numbers
        int prev = 0;
        int current = 1;
        fibonacciNumbers.add(prev);
        fibonacciNumbers.add(current);

        // Compute the remaining Fibonacci numbers
        for (int i = 2; i < count; i++) {
            int next = prev + current;
            fibonacciNumbers.add(next);
            prev = current;
            current = next;
        }

        return fibonacciNumbers;
    }

}

// In this program, we define a method called computeFibonacciNumbers that takes an integer count as input.
// Inside the method, we create an ArrayList called fibonacciNumbers to store the Fibonacci numbers.
// We start by computing the first two Fibonacci numbers (0 and 1) and adding them to the list.
// Then, we use a loop to compute the remaining Fibonacci numbers by summing the previous two numbers
// and adding the result to the list. We also update the prev and current variables accordingly.
// Finally, we return the list of Fibonacci numbers. In this case, the output will be:
//Copy code
//First five Fibonacci numbers: [0, 1, 1, 2, 3]
//since the first five Fibonacci numbers are [0, 1, 1, 2, 3].
