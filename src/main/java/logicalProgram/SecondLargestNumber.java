package logicalProgram;
// java program raw logic write a program to find 2nd largest number from given array input - {15,16,52,89,93,20,87,42}
public class SecondLargestNumber {
    public static void main(String[] args) {
        int[] numbers = {15, 16, 52, 89, 93, 20, 87, 42};
        int firstLargest, secondLargest;

        if (numbers.length < 2) {
            System.out.println("Array must contain at least two elements.");
            return;
        }

        firstLargest = secondLargest = Integer.MIN_VALUE;

        for (int number : numbers) {
            if (number > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = number;
            } else if (number > secondLargest && number != firstLargest) {
                secondLargest = number;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("There is no second largest element.");
        } else {
            System.out.println("The second largest number is: " + secondLargest);
        }
    }
}
