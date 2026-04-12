package basicJavaCode;

public class program2 {
    public static void main(String[] args) {

         //using for loop print below pattern
                /* 1234
                   567
                   89
                   10*/
        int k=1;
        for (int i=0;i<=5;i++)
        {
            for (int j=1;j<5-i;j++)
            {

                System.out.print(k);
                System.out.print("\t");
                k++;

            }
System.out.println();
        }
    }
}

