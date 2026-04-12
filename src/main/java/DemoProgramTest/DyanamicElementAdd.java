package DemoProgramTest;

import java.util.Arrays;
import java.util.Scanner;

public class DyanamicElementAdd {
    public static  void main (String [] args) {
        int a[] = new int[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i <a.length; i++) {
            a[i]=sc.nextInt();
            System.out.println("enter element"+i+ ":");
            System.out.println(Arrays.toString(a));
        }

    }

}
