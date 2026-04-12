package basicJavaCode;
//0
//10
//210
//3210
//43210
public class program9 {
    public static void main(String[] args) {
        for (int i = 1; i < 6; i++) {
            for (int j = i - 1; j >= 0; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
