package DemoProgramTest;

public class CountEvenOddNumber {
    public static void main (String [] args)
    {
        int num=123456;
        int evenCount=0;
        int oddCount=0;

        while(num>0)
        {
            if(num%2==0)
            {
                evenCount++;
            }
            else
            {
                oddCount++;

            }
           num=num/10;
        } System.out.println("even number " +evenCount);
        System.out.println("odd number count "+oddCount);

    }
}
