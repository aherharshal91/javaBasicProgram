package basicJavaCode;
/*
888888
 8888
  88
   8
 */
public class pattern1 {

    public static void main(String[] args) {
        int[] numbers = {6, 4, 2, 1}; // Number of 8s in each row
        for (int i = 0; i < numbers.length; i++) {
            // Print spaces
            for (int s = 0; s < i; s++) {
                System.out.print(" ");
            }
            // Print 8s
            for (int j = 0; j < numbers[i]; j++) {
                System.out.print("8");
            }
            System.out.println();
        }
    }

}
