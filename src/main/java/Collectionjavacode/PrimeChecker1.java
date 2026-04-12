package Collectionjavacode;

public class PrimeChecker1 {

    public static void main(String[] args) {
        int number = 97;
        boolean isPrime = checkPrime(number);
        System.out.println(number + " is prime? " + isPrime);
    }

    private static boolean checkPrime(int number) {
        if (number <= 1) {
            return false;
        }

        // Check if the number is divisible by any number from 2 to its square root
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

}
