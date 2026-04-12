package Collectionjavacode;
import java.util.Arrays;


// java program raw logic  with collection framework
// write a code on array left shift by element by 1 position input - {5,1,2,7,6,3,4,9}
public class ArrayLeftShift {
    public static void main(String[] args) {
        int[] array = {5, 1, 2, 7, 6, 3, 4, 9};
        leftShiftArray(array);
        System.out.println(Arrays.toString(array));
    }

    private static void leftShiftArray(int[] array) {
        // Store the first element in a temporary variable
        int firstElement = array[0];

        // Shift each element to the left by 1 position
        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }

        // Assign the first element to the last position
        array[array.length - 1] = firstElement;
    }


}

// In this program, we define a method called leftShiftArray that takes an integer array as input.
// Inside the method, we store the first element of the array in a temporary variable.
// Then, we shift each element to the left by 1 position using a loop.
// After shifting all elements, we assign the first element to the last position in the array.
// Finally, we print the modified array using Arrays.toString(array). In this case, the output will be:
//Copy code
//[1, 2, 7, 6, 3, 4, 9, 5]
//since the array {5, 1, 2, 7, 6, 3, 4, 9} is left-shifted by 1 position to become {1, 2, 7, 6, 3, 4, 9, 5}.