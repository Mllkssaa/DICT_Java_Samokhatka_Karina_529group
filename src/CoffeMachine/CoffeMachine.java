package CoffeMachine;

import java.util.Scanner;

public class CoffeMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int beans = 120;
        int water = 400;
        int milk = 540;
        int cups = 9;
        int money = 550;

        while (true) {
            System.out.println("Write action (buy, fill, take, exit): ");
            String action = scanner.next();

            if (action.equals("buy")) {
                System.out.println("What do you want to buy?: 1 - espresso, 2 - latte, 3 - cappuccino.");
                String choice = scanner.next();

                if (choice.equals("1")) {
                    if (water >= 250 && beans >= 15 && cups > 0) {
                        water -= 250;
                        beans-= 15;
                        money += 4;
                        cups--;
                        System.out.println("I have enough resources, making you a coffee.. ... ..");
                    } else {
                        System.out.println("Sorry, not enough ingredients!");
                    }
                } else if (choice.equals("2")) {
                    if (water >= 350 && milk >= 80 && beans >= 20 && cups > 0) {
                        water -= 350;
                        milk -= 80;
                        beans-= 20;
                        money += 8;
                        cups--;
                        System.out.println("I have enough resources, making you a coffee.. ... ..");
                    } else {
                        System.out.println("Sorry, not enough ingredients!");
                    }
                } else if (choice.equals("3")) {
                    if (water >= 200 && milk >= 100 && beans >= 15 && cups > 0) {
                        water -= 200;
                        milk -= 100;
                        beans-= 15;
                        money += 7;
                        cups--;
                        System.out.println("I have enough resources, making you a coffee.. ... ..");
                    } else {
                        System.out.println("Sorry, not enough ingredients!");
                    }
                } else if (choice.equals("back")) {
                    continue;
                }

            } else if (action.equals("fill")) {
                System.out.println("Write how many ml of water you want to add: ");
                water += scanner.nextInt();

                System.out.println("Write how many ml of milk you want to add: ");
                milk += scanner.nextInt();

                System.out.println("Write how many grams of coffee beans you want to add: ");
                beans += scanner.nextInt();

                System.out.println("Write how many disposable cups you want to add: ");
                cups += scanner.nextInt();
            } else if (action.equals("take")) {
                System.out.println("I gave you $" + money + ".");
                money = 0;
            } else if (action.equals("exit")) {
                break;
            }

            System.out.println();
            System.out.println("The Coffee Machine has:");
            System.out.println(water + " ml of water");
            System.out.println(milk + " ml of milk");
            System.out.println(beans + " gram of beans");
            System.out.println(cups + " disposable cups");
            System.out.println("$ " + money + " of money");
            System.out.println();
        }

    }
}
