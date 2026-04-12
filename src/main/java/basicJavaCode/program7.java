package basicJavaCode;

public class program7 {
    public static void main(String[] args) {

        //using for loop print below pattern
        /*
         *	*	*	*
         *	*	*
         *	*
         *
         */

        for (int i=1;i<5;i++) {
            for (int j = 1; j <= 5 - i; j++) {

                System.out.print("*");
                System.out.print("\t");


            }
            System.out.println();
        }

        }



    }



