package logicalProgram;
// java program raw logic write a code to print globant when three consecutive number appear  input - {12,13,15,14,17,18,19,20}
public class ConsecutiveNumbers {

    public static void main(String[] args) {
        int[] numbers = {12, 13, 15, 14, 17, 18, 19, 20};
        checkConsecutiveNumbers(numbers);
    }

    public static void checkConsecutiveNumbers(int[] numbers) {
        for (int i = 0; i < numbers.length - 2; i++) {
            if (numbers[i] + 1 == numbers[i + 1] && numbers[i + 1] + 1 == numbers[i + 2]) {
                System.out.println("Globant");
                return;
            }
        }
    }
}
