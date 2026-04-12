package Collectionjavacode;

import java.util.Arrays;

// java program raw logic  with collection framework
// write a code to check two array are identical input 1 - {5,1,3,9}, input 2 - {5,1,3,9}
public class ArrayComparator {
    public static void main(String[] args) {
        int[] array1 = {5, 1, 3, 9};
        int[] array2 = {5, 1, 3, 9};
        boolean isIdentical = checkArrayEquality(array1, array2);
        System.out.println("Are the arrays identical? " + isIdentical);
    }

    private static boolean checkArrayEquality(int[] array1, int[] array2) {
        // Check if the arrays have the same length
        if (array1.length != array2.length) {
            return false;
        }

        // Sort the arrays
        Arrays.sort(array1);
        Arrays.sort(array2);

        // Check if the sorted arrays are equal element by element
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }

        return true;
    }

}
// In this program, we define a method called checkArrayEquality that takes two integer arrays array1 and array2 as input.
// Inside the method, we first check if the arrays have the same length.
// If they don't, we return false because they cannot be identical.
// Next, we sort both arrays using Arrays.sort() method.
// Finally, we compare the elements of the sorted arrays element by element.
// If any pair of elements are not equal, we return false. If all the elements are equal, we return true. In this case, the output will be:
//Copy code
//Are the arrays identical? true
//since the arrays {5, 1, 3, 9} and {5, 1, 3, 9} are identical.
