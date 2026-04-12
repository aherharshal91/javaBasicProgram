package DemoProgramTest;

public class reverseStringBul {
    public static void main(String[] args){

        String a="harshal";
        String rev="";
        StringBuilder str= new StringBuilder();
        for(int i=a.length()-1;i>=0;i--)
        {
            str.append(a.charAt(i));
        }System.out.print(str.toString());

    }
}
