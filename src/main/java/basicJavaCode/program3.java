package basicJavaCode;

public class program3 {
    public static void main(String[] args) {

         //using for loop print below pattern
                /*  1
                    2	3
                    4	5	6
                    7	8	9	10
                    */
        int k=1;
       // for (int i=5;i>=0;i--)
        for (int i=1;i<5;i++)
        {
           // for (int j=1;j<5-i;j++)
            for (int j=1;j<=i;j++)
            {

                System.out.print(k);
                System.out.print("\t");
                k++;

            }
System.out.println();
        }
    }
}

