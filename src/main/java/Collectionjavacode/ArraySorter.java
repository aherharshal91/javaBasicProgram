package Collectionjavacode;

// java program raw logic  with collection framework
// write a code sort the array without using predefine method input - {5,1,2,7,6,3,4,9}
public class ArraySorter {
    public static void main(String[] args) {
        int[] array = {5, 1, 2, 7, 6, 3, 4, 9};
        sortArray(array);
        printArray(array);
    }

    private static void sortArray(int[] array) {
        int n = array.length;

        // Perform bubble sort algorithm
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap elements if they are in the wrong order
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    private static void printArray(int[] array) {
        System.out.print("Sorted array: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

}
// in this program, we use the bubble sort algorithm to sort the array.
// The bubble sort algorithm compares adjacent elements and swaps them
// if they are in the wrong order. We repeat this process until the entire array is sorted.
// The sortArray method performs the bubble sort algorithm on the input array.
// The printArray method is used to print the sorted array. In this case, the output will be:
//Copy code
//Sorted array: 1 2 3 4 5 6 7 9
//since the array {5, 1, 2, 7, 6, 3, 4, 9} is sorted using the bubble sort algorithm

