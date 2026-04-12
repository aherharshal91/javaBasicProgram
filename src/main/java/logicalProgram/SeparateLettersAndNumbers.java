package logicalProgram;
// java program raw logic write a code  which separate the letter and number from string input -h2n9fpn2qk2 output - hnfpnqk2922
public class SeparateLettersAndNumbers {

    public static void main(String[] args) {
        String input = "h2n9fpn2qk2";
        StringBuilder letters = new StringBuilder();
        StringBuilder numbers = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                letters.append(c);
            } else if (Character.isDigit(c)) {
                numbers.append(c);
            }
        }

        String result = letters.toString() + numbers.toString();
        System.out.println("Output: " + result);
    }
}
