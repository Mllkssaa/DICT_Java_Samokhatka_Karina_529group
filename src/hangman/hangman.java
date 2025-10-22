import java.util.Random;
import java.util.Scanner;

public class hangman {
    public static void main(String[] args) {
        System.out.println("HANGMAN");

        String[] words = {"python", "java", "javascript", "kotlin"};

        Random random = new Random();
        String word = words[random.nextInt(words.length)];

        Scanner scanner = new Scanner(System.in);
        System.out.print("Guess the word: > ");
        String guess = scanner.nextLine().trim().toLowerCase();

        if (guess.equals(word)) {
            System.out.println("You survived!");
        } else  {
            System.out.println("Your lost!");
        }
    }
}
