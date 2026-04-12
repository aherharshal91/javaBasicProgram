package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

// Java program raw logic  with collection framework
// write a program return arraylist of first 10 prime number in range of [100, 500]
public class PrimeNumberGenerator {
    public static void main(String[] args) {
        List<Integer> primeNumbers = generatePrimeNumbers(100, 500, 10);


        System.out.println("First 10 prime numbers in the range [100, 500]: " + primeNumbers);
    }


    private static List<Integer> generatePrimeNumbers(int start, int end, int count) {
        List<Integer> primeNumbers = new ArrayList<>();


        for (int number = start; number <= end; number++) {
            if (isPrime(number)) {
                primeNumbers.add(number);
                if (primeNumbers.size() == count) {
                    break;
                }
            }
        }


        return primeNumbers;
    }


    private static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }


        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }


        return true;
    }

}

// In this program, we define a method called generatePrimeNumbers that takes the start and end range values, as well as the count of prime numbers to generate, as input.
//Inside the generatePrimeNumbers method, we create an ArrayList called primeNumbers to store the prime numbers.
// We iterate through each number in the range, starting from the start value and ending at the end value.
//For each number, we check if it is prime by calling the isPrime method.
// The isPrime method checks if a number is prime by iterating from 2 to the square root of the number and checking if the number is divisible by any of the iterations.
//If a number is prime, we add it to the primeNumbers list.
// We also check if the desired count of prime numbers has been reached.
// If it has, we break out of the loop to stop generating more prime numbers.
//Finally, we return the primeNumbers list.
//In the main method, we call the generatePrimeNumbers method with the range [100, 500] and count 10.
// We then print the resulting ArrayList of prime numbers.
//The output will be:
//Copy code
//First 10 prime numbers in the range [100, 500]: [101, 103, 107, 109, 113, 127, 131, 137, 139, 149]
//since the program generates the first 10 prime numbers in the range [100, 500], which are [101, 103, 107, 109, 113, 127, 131, 137, 139, 149].
