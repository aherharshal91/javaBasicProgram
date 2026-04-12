package logicalProgram;
//  java program raw logic write a program to find maximum repeating character from string input (globant india) output i
import java.util.HashMap;
import java.util.Map;

public class MaxRepeatingCharacter {

    public static void main(String[] args) {
        String input = "globant india";
        char maxChar = getMaxRepeatingCharacter(input);
        System.out.println("The maximum repeating character is: " + maxChar);
    }

    public static char getMaxRepeatingCharacter(String input) {
        Map<Character, Integer> charCountMap = new HashMap<>();
        int maxCount = 0;
        char maxChar = ' ';

        for (char c : input.toCharArray()) {
            if (c != ' ') { // Ignore spaces
                charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
                if (charCountMap.get(c) > maxCount) {
                    maxCount = charCountMap.get(c);
                    maxChar = c;
                }
            }
        }
        return maxChar;
    }
}
