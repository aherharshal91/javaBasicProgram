package basicJavaCode;

import java.util.ArrayList;
import java.util.List;
//  write java code
//8888888
// 88888
//  888
//   8

public class paramidPatternCreator4 {
    public static void main(String[] args) {
        int rows = 4;
        createPattern(rows);
    }

    private static void createPattern(int rows) {
        int num = 8;
        int spaces = 0;

        for (int i = 1; i <= rows; i++) {
            // Create a list to store the characters for the current row
            List<String> characters = new ArrayList<>();

            // Add the required number of spaces for the current row
            for (int j = 1; j <= spaces; j++) {
                characters.add(" ");
            }

            // Add the number for the current row
            for (int j = 1; j <= 2 * (rows - i) + 1; j++) {
                characters.add(String.valueOf(num));
            }

            // Join the characters and print the row
            String pattern = String.join("", characters);
            System.out.println(pattern);

            // Increase the number of spaces for the next row
            spaces++;
        }
    }

}
