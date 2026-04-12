package DemoProgramTest;

import java.util.Scanner;

public class PalidromNumber {

    public static void main (String [] args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the number");
        int num=sc.nextInt();
       // int num=16461;
        int actualNum=num;
        int rev=0;
        while (num!=0)
        {
            rev=rev*10+ num%10;
            num=num/10;

        }
        if (rev==actualNum)
        {
            System.out.print("number is palidropm");

        }
        else
        {
            System.out.print("not palidropm");
        }
    }
}
