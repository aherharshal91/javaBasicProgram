package logicalProgram;
// java program raw logic write a program to find 2nd maximum number of array input {15,20,2,7,6,3,4,9 } output 15
public class SecondMaxFinder {

    public static void main(String[] args) {
        int[] numbers = {15, 20, 2, 7, 6, 3, 4, 9};
        System.out.println("Second maximum number is: " + findSecondMax(numbers));
    }

    public static int findSecondMax(int[] array) {
        if (array == null || array.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements.");
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : array) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }
        }

        return secondMax;
    }
}
