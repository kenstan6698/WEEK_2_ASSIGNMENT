import java.util.Scanner;

public class Main {
    public static String reverseEachWord(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (int wordIndex = 0; wordIndex < words.length; wordIndex++) {
            String word = words[wordIndex];
            StringBuilder reversedWord = new StringBuilder();

            for (int characterIndex = word.length() - 1; characterIndex >= 0; characterIndex--) {
                reversedWord.append(word.charAt(characterIndex));
            }

            if (wordIndex > 0) {
                result.append(' ');
            }
            result.append(reversedWord);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sentence = scanner.nextLine();
        System.out.println(reverseEachWord(sentence));
        scanner.close();
    }
}
