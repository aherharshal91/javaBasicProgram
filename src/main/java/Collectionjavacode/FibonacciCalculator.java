package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;
// java program raw logic  with collection framework write a code compute the first five Fibonacci number
public class FibonacciCalculator {
    public static void main(String[] args) {
        List<Integer> fibonacciNumbers = computeFibonacciNumbers(5);
        System.out.println("First five Fibonacci numbers: " + fibonacciNumbers);
    }

    private static List<Integer> computeFibonacciNumbers(int count) {
        List<Integer> fibonacciNumbers = new ArrayList<>();

        // Compute the Fibonacci numbers
        int num1 = 0;
        int num2 = 1;

        for (int i = 0; i < count; i++) {
            fibonacciNumbers.add(num1);

            int sum = num1 + num2;
            num1 = num2;
            num2 = sum;
        }

        return fibonacciNumbers;
    }

}

// In this program, we define a method called computeFibonacciNumbers that takes an integer count as input.
// Inside the method, we create an ArrayList called fibonacciNumbers to store the Fibonacci numbers.
// We start by initializing two variables num1 and num2 to represent the first two Fibonacci numbers (0 and 1).
// Then, we use a loop to compute the remaining Fibonacci numbers by summing num1 and num2,
// updating the values of num1 and num2 accordingly. Finally, we return the list of Fibonacci numbers.
// In this case, the output will be:
//Copy code
//First five Fibonacci numbers: [0, 1, 1, 2, 3]
//since the first five Fibonacci numbers are [0, 1, 1, 2, 3].
