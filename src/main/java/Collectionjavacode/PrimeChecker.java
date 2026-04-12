package Collectionjavacode;
// java program raw logic  with collection framework write a code to check given number is prime  input - 97
public class PrimeChecker {
    public static void main(String[] args) {
        int number = 97;
        boolean isPrime = checkPrime(number);
        System.out.println(number + " is prime? " + isPrime);
    }

    private static boolean checkPrime(int number) {
        // Check if the number is less than 2
        if (number < 2) {
            return false;
        }

        // Check for divisibility by numbers up to the square root of the number
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

}

// In this program, we define a method called checkPrime that takes an integer number as input.
// Inside the method, we first check if the number is less than 2 because prime numbers are defined as greater than 1.
// Then, we iterate from 2 to the square root of the number and check if the number is divisible by any of these values
// . If the number is divisible by any value, it is not prime and we return false.
// If the number is not divisible by any value, it is prime and we return true. In this case, the output will be:
//Copy code
//97 is prime? true
//since 97 is a prime number.
