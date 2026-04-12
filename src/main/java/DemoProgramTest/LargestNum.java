package DemoProgramTest;

import java.util.Scanner;

public class LargestNum {

    public static void main(String [] args)
    {

        Scanner sc= new Scanner(System.in);
        System.out.println("enter first number");
        int a= sc.nextInt();

        System.out.println("enter second number");
        int b= sc.nextInt();

        System.out.println("enter third number");
        int c=sc.nextInt();

        //int a =10;
        //int b=20;
        //int c=12;

        if(a>b && a>c)
        {
            System.out.println("a is largest num"+a);
        }
        else if(b>c && b>a)
        {
            System.out.println("b is largest number"+b);
        }
        else
        {
            System.out.println("c is largest number"+c);
        }
    }
}
