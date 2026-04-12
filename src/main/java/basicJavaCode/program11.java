package basicJavaCode;
/*
1
2	1
3	2	1
4	3	2	1
5	4	3	2	1
5	4	3	2	1
4	3	2	1
3	2	1
2	1
1
 */
public class program11 {
    public static void main(String [] args)
    {
        for (int i=6;i>=1;i--)
        {
            for (int j=6-i;j>=1;j--)
            {
                System.out.print(j);
                System.out.print("\t");
            }
            System.out.println("");
        }

        for(int p=1;p<6;p++)  // difference step in program 10 and 11
        {
            for(int n=6-p;n>=1;n--)
            {
                System.out.print(n);
                System.out.print("\t");
            }
            System.out.println();

        }
    }
}
