package logicalProgram;
// java program raw logic  write a code  that convert first letter in capital letter input - i love my india
public class CapitalizeFirstLetter {

    public static void main(String[] args) {
        String input = "i love my india";
        String result = capitalizeFirstLetters(input);
        System.out.println(result);
    }

    public static String capitalizeFirstLetters(String input) {
        String[] words = input.split(" ");
        StringBuilder capitalized = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                capitalized.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }

        return capitalized.toString().trim();
    }
}
