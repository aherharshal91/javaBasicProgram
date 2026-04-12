package logicalProgram;
// java program raw logic write a code on array left shift by element by 1 position input - {5,1,2,7,6,3,4,9}
public class ArrayLeftShift {
    public static void main(String[] args) {
        int[] array = {5, 1, 2, 7, 6, 3, 4, 9};

        // Perform left shift by one position
        int firstElement = array[0];
        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }
        array[array.length - 1] = firstElement;

        // Print the shifted array
        System.out.println("Array after left shift by one position:");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
}
