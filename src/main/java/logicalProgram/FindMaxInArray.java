package logicalProgram;

// java program raw logic  write a program to find maximum number of array input {5,1,2,7,6,3,4,9} output 9
public class FindMaxInArray {

    public static void main(String[] args) {
        int[] numbers = {5, 1, 2, 7, 6, 3, 4, 9};
        int max = findMax(numbers);
        System.out.println("The maximum number in the array is: " + max);
    }

    public static int findMax(int[] array) {
        int max = array[0]; // Assume the first element is the maximum initially
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i]; // Update max if a larger number is found
            }
        }
        return max;
    }
}
