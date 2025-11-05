package TicTacToe;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] grid = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };

        printGrid(grid);
        char player = 'X';

        while (true) {
            int x, y;
            while (true) {
                System.out.print("Enter the coordinates: ");
                String xStr = scanner.next();
                if (!xStr.matches("\\d+")) {
                    System.out.println("You should enter numbers!");
                    continue;
                }
                x = Integer.parseInt(xStr);
                if (!scanner.hasNextInt()) {
                    System.out.println("You should enter numbers!");
                    scanner.nextLine();
                    continue;
                }
                y = scanner.nextInt();

                if (x < 1 || x > 3 || y < 1 || y > 3) {
                    System.out.println("Coordinates should be from 1 to 3!");
                    continue;
                }

                if (grid[x - 1][y - 1] != ' ') {
                    System.out.println("This cell is occupied! Choose another one!");
                    continue;
                }
                break;
            }

            grid[x - 1][y - 1] = player;
            printGrid(grid);

            String result = checkGameState(grid);
            if (!result.equals("Game not finished")) {
                System.out.println(result);
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }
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

    public static boolean win(char[][] g, char p) {
        for (int i = 0; i < 3; i++)
            if ((g[i][0] == p && g[i][1] == p && g[i][2] == p) ||
                    (g[0][i] == p && g[1][i] == p && g[2][i] == p))
                return true;
        return (g[0][0] == p && g[1][1] == p && g[2][2] == p) ||
                (g[0][2] == p && g[1][1] == p && g[2][0] == p);
    }

    public static String checkGameState(char[][] g) {
        if (win(g, 'X')) return "X wins";
        if (win(g, 'O')) return "O wins";

        for (char[] r : g)
            for (char c : r)
                if (c == ' ') return "Game not finished";

        return "Draw";
    }
}

