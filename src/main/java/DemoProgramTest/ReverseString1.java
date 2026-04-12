package DemoProgramTest;

public class ReverseString1 {
    public static void main (String[] args)
    {
        System.out.println(reversStr("Apple"));
    }

    public static  String reversStr(String s)
    {
        StringBuilder Str = new StringBuilder();
        for (int i=s.length()-1;i>=0;i--)
        {
            Str.append(s.charAt(i));

        }return Str.toString();
    }
}
