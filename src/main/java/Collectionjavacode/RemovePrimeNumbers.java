package Collectionjavacode;
import java.util.ArrayList;
import java.util.Iterator;
public class RemovePrimeNumbers {
    public static void main(String[] args) {
        // Initializing the ArrayList with given values
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(23);
        numbers.add(4);
        numbers.add(7);
        numbers.add(45);
        numbers.add(41);
        numbers.add(43);
        numbers.add(27);
        numbers.add(12);
        numbers.add(59);
        numbers.add(69);
        numbers.add(89);
        numbers.add(76);
        numbers.add(71);
        numbers.add(73);
        numbers.add(34);
        numbers.add(83);
        numbers.add(90);
        numbers.add(96);

        System.out.println("Original List: " + numbers);

        // Remove all prime numbers from the ArrayList
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            Integer number = iterator.next();
            if (isPrime(number)) {
                iterator.remove();
            }
        }

        // Display the updated ArrayList
        System.out.println("Updated List (Prime numbers removed): " + numbers);
    }

    // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false; // 0 and 1 are not prime numbers
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false; // Found a divisor, so not prime
            }
        }
        return true; // No divisors found, so it is prime
    }
}


//  Initialization: We create an ArrayList called numbers and populate it with the specified integers.
//Iterator Usage: An Iterator is used to traverse the list, allowing safe removal of elements without causing ConcurrentModificationException.
//Prime Checking: The isPrime(int num) method checks if a number is prime:
//Returns false for numbers less than or equal to 1.
//Checks for factors from 2 up to the square root of the number.
//Removal of Primes: During iteration, if a number is found to be prime, it is removed from the ArrayList.
//Output: The program prints the original list and the modified list after removing the prime numbers.
// When you run the program, it will produce the following output:
//
//Copy code
//
//Original List: [23, 4, 7, 45, 41, 43, 27, 12, 59, 69, 89, 76, 71, 73, 34, 83, 90, 96]
//Updated List (Prime numbers removed): [4, 45, 27, 12, 69, 76, 34, 90, 96]
//This output confirms that all prime numbers have been successfully removed from the original ArrayList.