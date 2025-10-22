import java.util.Random;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class hangman {
    public static void main(String[] args) {
        System.out.println("HANGMAN");
        Scanner scanner = new Scanner(System.in);
        String command;

        while (true) {
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: > ");
            command = scanner.nextLine().trim().toLowerCase();

            if (command.equals("exit")) {
                break;
            } else if (command.equals("play")) {
                playGame(scanner);
            }
        }
    }

    private static void playGame(Scanner scanner) {
        String[] words = {"python", "java", "javascript", "kotlin"};
        Random random = new Random();
        String word = words[random.nextInt(words.length)];

        char[] guessed = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            guessed[i] = '-';
        }

        Set<Character> guessedLetters = new HashSet<>();
        int attempts = 8;

        while (attempts > 0) {
            System.out.println("\n" + new String(guessed));
            System.out.print("Input a letter: > ");
            String input = scanner.nextLine().toLowerCase();

            if (input.length() != 1) {
                System.out.println("You should input a single letter!");
                continue;
            }

            char letter = input.charAt(0);

            if (!Character.isLowerCase(letter) || !Character.isAlphabetic(letter)) {
                System.out.println("Please enter a lowercase English letter!");
                continue;
            }

            if (guessedLetters.contains(letter)) {
                System.out.println("You've already guessed this letter!");
                continue;
            }

            guessedLetters.add(letter);
            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == letter) {
                    guessed[i] = letter;
                    found = true;
                }
            }

            if (!found) {
                attempts--;
                System.out.println("That letter doesn't appear in the word. Attempts left: " + attempts);
            }

            if (new String(guessed).equals(word)) {
                System.out.println("\n" + word);
                System.out.println("You guessed the word!");
                System.out.println("You survived!");
                return;
            }
        }

        System.out.println("You lost!");
    }
}
