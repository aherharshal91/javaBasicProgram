package DemoProgramTest;

public class swapNumber {
    public static void main (String[] args) throws java.lang.Exception
    {
        int a= 10;
        int b=20;

	/*	int temp= a;
		a=b;
		b=temp;
		System.out.println(b);*/

        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("Message"+a+"b......"+b);

    }
}
