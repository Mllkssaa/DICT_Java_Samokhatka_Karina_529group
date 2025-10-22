import java.util.Random;
import java.util.Scanner;

public class hangman {
    public static void main(String[] args) {
        System.out.println("HANGMAN");

        String[] words = {"python", "java", "javascript", "kotlin"};
        Random random = new Random();
        String word = words[random.nextInt(words.length)];

        char[] guessed = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            guessed[i] = '-';
        }

        Scanner scanner = new  Scanner(System.in);
        int attempts = 8;

        while (attempts > 0) {
            System.out.println("\nWord: " + new String(guessed));
            System.out.println("Guess a letter: ");
            String input = scanner.nextLine().toLowerCase();

            if (input.length() != 1) {
                System.out.println("Please, enter only one letter!");
                continue;
            }

            char letter = input.charAt(0);
            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == letter) {
                    guessed[i] = letter;
                    found = true;
                }
            }

            if (!found) {
                attempts--;
                System.out.println("That letter doesn’t appear in the word. Attempts left: " + attempts);
            }

            if (new String(guessed).equals(word)) {
                System.out.println("\n" + word);
                System.out.println("You survived!");
                return;
            }
        }

    }
}
