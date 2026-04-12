package logicalProgram;
// java program raw logic write a code how find largest and smallest number in an array

public class FindLargestAndSmallest {

    public static void main(String[] args) {
        int[] numbers = {3, 5, 7, 2, 8, -1, 4, 10, 12};

        // Initialize the largest and smallest with the first element of the array
        int largest = numbers[0];
        int smallest = numbers[0];

        // Traverse the array
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            } else if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("Largest number is: " + largest);
        System.out.println("Smallest number is: " + smallest);
    }
}
