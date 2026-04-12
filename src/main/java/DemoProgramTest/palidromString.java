package DemoProgramTest;

import java.util.Scanner;

public class palidromString {
    public static void main (String [] args)
    {
       /* Scanner sc= new Scanner(System.in);
        System.out.println("enter the string");
        String a=sc.next(); */
        String a="madam";
        String actualString=a;
        String rev="";
        for (int i=a.length()-1;i>=0;i--)
        {
            rev= rev +a.charAt(i);

        }
        if (actualString.equals(rev))
        {
            System.out.println("String is palidrom"+rev);

        }
        else
        {
            System.out.println("String not a palidrom");
        }
    }
}
