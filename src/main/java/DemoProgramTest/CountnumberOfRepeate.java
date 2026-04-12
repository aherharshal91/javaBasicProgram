package DemoProgramTest;

public class CountnumberOfRepeate {
    public static void main (String[] args)

    {
      int a[]= {11,10,12,13,11,15,11,12,16};
      int num=11;
      int count=0;
      for(int  x:a)
      {
          if(x==num)
          {
              count++;

          }
      }System.out.println(count);
    }
}
