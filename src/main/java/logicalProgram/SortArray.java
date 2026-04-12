package logicalProgram;
// java program raw logic write a code sort the array without using predefine method input - {5,1,2,7,6,3,4,9}
public class SortArray {

    public static void main(String[] args) {
        int[] array = {5, 1, 2, 7, 6, 3, 4, 9};

        // Bubble Sort Algorithm
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap array[j] and array[j + 1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        // Print sorted array
        System.out.println("Sorted array:");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
}
