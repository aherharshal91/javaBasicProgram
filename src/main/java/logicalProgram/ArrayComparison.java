package logicalProgram;

// java program raw logic write a code to check two array are identical input 1 - {5,1,3,9}, input 2 - {5,1,3,9}
public class ArrayComparison {
    public static void main(String[] args) {
        int[] array1 = {5, 1, 3, 9};
        int[] array2 = {5, 1, 3, 9};

        boolean areIdentical = areArraysIdentical(array1, array2);

        if (areIdentical) {
            System.out.println("The arrays are identical.");
        } else {
            System.out.println("The arrays are not identical.");
        }
    }

    public static boolean areArraysIdentical(int[] arr1, int[] arr2) {
        // Check if lengths are different
        if (arr1.length != arr2.length) {
            return false;
        }

        // Compare elements
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }

        return true;
    }
}
