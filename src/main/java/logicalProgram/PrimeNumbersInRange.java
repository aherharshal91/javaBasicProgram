package logicalProgram;

import java.util.ArrayList;

public class PrimeNumbersInRange {

    public static void main(String[] args) {
        ArrayList<Integer> primeNumbers = getFirstTenPrimesInRange(100, 500);
        System.out.println(primeNumbers);
    }

    public static ArrayList<Integer> getFirstTenPrimesInRange(int start, int end) {
        ArrayList<Integer> primes = new ArrayList<>();
        for (int i = start; i <= end && primes.size() < 10; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        return primes;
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
