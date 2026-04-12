package logicalProgram;
// java program raw logic write a code compute the first five Fibonacci number

public class Fibonacci {

    public static void main(String[] args) {
        int n = 5; // Number of Fibonacci numbers to generate
        int[] fibonacciSeries = new int[n];

        // Initialize the first two Fibonacci numbers
        fibonacciSeries[0] = 0;
        fibonacciSeries[1] = 1;

        // Compute the remaining Fibonacci numbers
        for (int i = 2; i < n; i++) {
            fibonacciSeries[i] = fibonacciSeries[i - 1] + fibonacciSeries[i - 2];
        }

        // Print the Fibonacci series
        System.out.println("First " + n + " Fibonacci numbers:");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacciSeries[i] + " ");
        }
    }
}
