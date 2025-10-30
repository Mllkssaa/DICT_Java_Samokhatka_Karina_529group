package CoffeMachine;

import java.util.Scanner;

public class CoffeMachine {
    enum State {
        CHOOSING_ACTION,
        CHOOSING_COFFEE,
        FILL_WATER,
        FILL_MILK,
        FILL_BEANS,
        FILL_CUPS
    }

    private static int water = 500;
    private static int milk = 550;
    private static int beans = 200;
    private static int cups = 10;
    private static int money = 550;
    private static State state = State.CHOOSING_ACTION;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printStatePrompt();

        while (scanner.hasNext()) {
            String input = scanner.next();
            handleInput(input);
        }
    }

    private static void handleInput(String input) {
        switch (state) {
            case CHOOSING_ACTION -> {
                switch (input) {
                    case "buy" -> {
                        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
                        state = State.CHOOSING_COFFEE;
                    }
                    case "fill" -> {
                        System.out.println("Write how many ml of water you want to add:");
                        state = State.FILL_WATER;
                    }
                    case "take" -> {
                        System.out.println("I gave you $" + money);
                        money = 0;
                        printStatePrompt();
                    }
                    case "remaining" -> {
                        printMachineState();
                        printStatePrompt();
                    }
                    case "exit" -> System.exit(0);
                    default -> System.out.println("Invalid input!");
                }
            }

            case CHOOSING_COFFEE -> {
                if (input.equals("back")) {
                    state = State.CHOOSING_ACTION;
                    printStatePrompt();
                    return;
                }

                switch (input) {
                    case "1" -> makeCoffee("Espresso", 250, 0, 16, 4);
                    case "2" -> makeCoffee("Latte", 350, 75, 20, 7);
                    case "3" -> makeCoffee("Cappuccino", 200, 100, 12, 6);
                    default -> System.out.println("Unknown coffee type sorry..");
                }

                state = State.CHOOSING_ACTION;
                printStatePrompt();
            }

            case FILL_WATER -> {
                water += Integer.parseInt(input);
                System.out.println("Write how many ml of milk you want to add:");
                state = State.FILL_MILK;
            }

            case FILL_MILK -> {
                milk += Integer.parseInt(input);
                System.out.println("Write how many grams of coffee beans you want to add:");
                state = State.FILL_BEANS;
            }

            case FILL_BEANS -> {
                beans += Integer.parseInt(input);
                System.out.println("Write how many disposable cups you want to add:");
                state = State.FILL_CUPS;
            }

            case FILL_CUPS -> {
                cups += Integer.parseInt(input);
                state = State.CHOOSING_ACTION;
                printStatePrompt();
            }
        }
    }

    private static void makeCoffee(String type, int waterNeed, int milkNeed, int beansNeed, int price) {
        if (water < waterNeed) {
            System.out.println("Sorry, not enough water!");
        } else if (milk < milkNeed) {
            System.out.println("Sorry, not enough milk!");
        } else if (beans < beansNeed) {
            System.out.println("Sorry, not enough coffee beans!");
        } else if (cups < 1) {
            System.out.println("Sorry, not enough cups!");
        } else {
            System.out.println("Starting to make a coffee");
            System.out.println("Grinding coffee beans");
            System.out.println("Boiling water");
            System.out.println("Mixing boiled water with crushed coffee beans");

            if (milkNeed > 0) {
                System.out.println("Pouring some milk into the cup");
            }

            System.out.println("Pouring coffee into the cup");
            System.out.println("Coffee is ready! (" + type + ")");

            water -= waterNeed;
            milk -= milkNeed;
            beans -= beansNeed;
            cups --;
            money += price;
        }
    }

    private static void printMachineState() {
        System.out.println("\nThe coffee machine has:");
        System.out.println(water + " ml of water");
        System.out.println(milk + " ml of milk");
        System.out.println(beans + " g of coffee beans");
        System.out.println(cups + " disposable cups");
        System.out.println("$" + money + " of money\n");
    }

    private static void printStatePrompt() {
        System.out.println("Write action (buy, fill, take, remaining, exit):");
    }
}

