package basicJavaCode;

public class program1 {
    public static void main(String[] args) {

        //using for loop print below pattern
                /* 1234
                   123
                   12
                   1*/

        for (int i=1;i<=5;i++)
        {
            for (int j=1;j<=5-i;j++)
            {
                System.out.print(j);
                System.out.print("\t");
            }
System.out.println();
        }
    }
}

