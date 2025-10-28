package CoffeMachine;

import java.util.Scanner;

public class CoffeMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write how many ml of water the coffee machine has: ");
        int water = scanner.nextInt();

        System.out.println("Write how many ml of milk the coffee machine has: ");
        int milk = scanner.nextInt();

        System.out.println("Write how many grams of coffee beans the coffee machine has: ");
        int beans = scanner.nextInt();

        System.out.println("Write how many cups of coffee you will need: ");
        int cupsNeed = scanner.nextInt();

        int waterForCup = 200;
        int milkForCup = 50;
        int beansForCup = 15;

        int possibleCups = Math.min(Math.min(water / waterForCup, milk / milkForCup), beans / beansForCup);

        if (possibleCups == cupsNeed) {
            System.out.println("Yes, I can make that amount of coffee");
        } else if (possibleCups > cupsNeed) {
            System.out.println("Yes, I can make that amount of coffee (and even" + (possibleCups - cupsNeed) + " more than that)");
        } else {
            System.out.println("No, I can make only " + possibleCups + " cups of coffee");

        }
    }
}
