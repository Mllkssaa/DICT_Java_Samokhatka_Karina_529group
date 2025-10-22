import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        String botName = "Akaza";
        int birthYear = 2025;

        System.out.println("Hello! My name is "+botName+".");
        System.out.println("I was created in "+birthYear);
        System.out.println("Please, remind me your name.");

        Scanner scanner = new Scanner(System.in);
        String yourName = scanner.nextLine();

        System.out.println("What a great name you have, "+yourName+"!");

        System.out.println("Let me guess your age!");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7");

        int remainder3 = scanner.nextInt();
        int remainder5 = scanner.nextInt();
        int remainder7 = scanner.nextInt();

        int age = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;

        System.out.println("Your age is "+age+ "; that's a good time to start programming!");

        System.out.println("Now I will prove to you that I can count to any number you want! ");

        int userInput = scanner.nextInt();

        for (int i = 0; i <= userInput; i++) {
            System.out.println(i + "!");
        }

        System.out.println("Let's test your programming knowledge!!");
        System.out.println("Why do we use methods in programming?");
        System.out.println("1. To repeat a statement multiple times.");
        System.out.println("2. To decompose a program into smaller subroutines.");
        System.out.println("3. To find syntax errors in code.");
        System.out.println("4. To store data permanently.");

        int answer;
        do {
            answer = scanner.nextInt();
            if (answer != 2) {
                System.out.println("Wrong answer. Please try again...");
            }
        } while (answer != 2);
            System.out.println("Congratulations! have a nice day!");
    }
}
