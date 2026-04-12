package basicJavaCode;
/*
1
*2
**3
***4
****5
 */
public class pattern3 {

    public static void main(String[] args) {
        int n = 5; // Number of rows
        for (int i = 1; i <= n; i++) {
            // Print stars before the number
            for (int s = 1; s < i; s++) {
                System.out.print("*");
            }
            // Print the number
            System.out.println(i);
        }
    }

}
