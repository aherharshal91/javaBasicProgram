package DemoProgramTest;

import java.util.Scanner;

public class revNumber1 {
    public static void main (String []args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int num=sc.nextInt();
        StringBuilder sb =new StringBuilder(String.valueOf(num));
        StringBuilder rev= sb.reverse();
        System.out.println(rev);
    }
}
