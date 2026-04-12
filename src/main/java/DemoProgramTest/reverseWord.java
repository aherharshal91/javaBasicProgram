package DemoProgramTest;

public class    reverseWord {
    public static void main (String[] args)
    {
System.out.println(reverse("I am the owner"));
    }
    public static String reverse(String str)
    {
        StringBuilder res = new StringBuilder();
        String[] word = str.split(" ");
        for (int i= word.length-1;i>=0;i--)
        {
            res.append(word[i]).append(" ");
        }
        return res.toString().trim();
    }
}
