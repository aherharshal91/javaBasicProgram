package DemoProgramTest;

import java.lang.reflect.Array;

import static javax.swing.text.html.HTML.Attribute.N;

public class ReverseString {
    public static void main(String [] args) {
        String s = "harshal";
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            //System.out.println(s.charAt(i));
            rev = rev + s.charAt(i);

        }
        System.out.println(rev);

        String a = "nashik";
        String rev1 = "";
        char b[] = a.toCharArray();
        for (int j = b.length - 1; j >= 0; j--) {
            rev1 = rev1 + b[j];
        }
        System.out.println(rev1);
    }

}
