package Collectionjavacode;

// java program raw logic  with collection framework
// write a code on array right shift by element by 1 position input - {5,1,2,7,6,3,4,9}

import java.util.Arrays;

public class RightShiftArray {
    public static void main(String[] args) {
        int[] array = {5, 1, 2, 7, 6, 3, 4, 9};
        rightShiftArray(array);
        System.out.println(Arrays.toString(array));
    }

    private static void rightShiftArray(int[] array) {
        // Store the last element in a temporary variable
        int lastElement = array[array.length - 1];

        // Shift each element to the right by 1 position
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }

        // Assign the last element to the first position
        array[0] = lastElement;
    }
}
