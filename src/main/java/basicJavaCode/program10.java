package basicJavaCode;


/*
1
2	1
3	2	1
4	3	2	1
6	5	4	3	2	1
5	4	3	2	1
4	3	2	1
3	2	1
2	1
1

 */
public class program10 {
    public static void main (String [] args)
    {
        for(int i=1;i<6;i++)
        {
            for (int j=i-1;j>=1;j--)
            {
                System.out.print(j);
                System.out.print("\t");
            }
            System.out.println();
        }

        for (int k=6;k>=1;k--)
        {
            for (int p=k;p>=1;p--)
            {
                System.out.print(p);
                System.out.print("\t");

            }
            System.out.println("");
        }

    }
}
