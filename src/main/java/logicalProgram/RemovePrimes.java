package logicalProgram;

import java.util.HashSet;
import java.util.Set;

// Java program raw logic write a program remove all prime number from given set input - {23,4,7,45,41,43,27,12,59,69,89,76,71,73,34,83,90,96}
public class RemovePrimes {

    public static void main(String[] args) {
        Set<Integer> numbers = new HashSet<>();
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

        numbers.removeIf(RemovePrimes::isPrime);

        System.out.println("Set after removing prime numbers: " + numbers);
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
