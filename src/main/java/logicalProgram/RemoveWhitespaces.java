package logicalProgram;
// java program raw logic write a code how to remove whitespaces from string without using replace and replace all input - i love my india
public class RemoveWhitespaces {

    public static void main(String[] args) {
        String input = "i love my india";
        StringBuilder result = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                result.append(c);
            }
        }

        System.out.println("String without whitespaces: " + result.toString());
    }
}
