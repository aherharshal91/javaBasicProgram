package basicJavaCode;
/*
1****
*2***
**3**
***4*
****5
 */
public class pattern2 {

    public static void main(String[] args) {
        int n = 5; // Number of rows
        for (int i = 1; i <= n; i++) {
            // Print spaces
            for (int s = 1; s < i; s++) {
                System.out.print("*");
            }
            // Print number
            System.out.print(i);
            // Print remaining stars
            for (int s = i; s < n; s++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
