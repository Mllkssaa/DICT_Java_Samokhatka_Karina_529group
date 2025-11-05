package TicTacToe;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter cells: ");
        String cells = scanner.nextLine();

        char[][] grid = new char[3][3];
        for (int i = 0; i < 9; i++) {
            grid[i / 3][i % 3] = cells.charAt(i);
        }

        printGrid(grid);

        while (true) {
            System.out.print("Enter the coordinates: ");
            String xStr = scanner.next();
            if (!xStr.matches("\\d+")) {
                System.out.println("You should enter numbers!");
                continue;
            }
            int x = Integer.parseInt(xStr);
            if (!scanner.hasNextInt()) {
                System.out.println("You should enter numbers!");
                scanner.nextLine();
                continue;
            }
            int y = scanner.nextInt();

            if (x < 1 || x > 3 || y < 1 || y > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            if (grid[x - 1][y - 1] != '_') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            grid[x - 1][y - 1] = 'X';
            break;
        }

        printGrid(grid);
    }

    public static void printGrid(char[][] grid) {
        System.out.println("---------");
        for (char[] row : grid) {
            System.out.print("| ");
            for (char c : row) System.out.print(c + " ");
            System.out.println("|");
        }
        System.out.println("---------");
    }
}

