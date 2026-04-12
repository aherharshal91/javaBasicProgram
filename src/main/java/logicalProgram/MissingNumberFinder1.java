package logicalProgram;

public class MissingNumberFinder1 {
    public static void main(String[] args) {
        int[] numbers = {1, 6, 2, 5, 7, 6, 3, 10};
        int missingNumber = findMissingNumber(numbers, 10);
        System.out.println("The missing number is: " + missingNumber);
    }

    public static int findMissingNumber(int[] numbers, int range) {
        boolean[] present = new boolean[range + 1];

        // Mark the numbers present in the array
        for (int number : numbers) {
            if (number <= range) {
                present[number] = true;
            }
        }

        // Find the missing number
        for (int i = 1; i <= range; i++) {
            if (!present[i]) {
                return i;
            }
        }

        // If no number is missing, return -1
        return -1;
    }
}
