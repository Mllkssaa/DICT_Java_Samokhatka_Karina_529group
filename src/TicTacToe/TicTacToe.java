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
        System.out.println(checkGameState(grid));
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

    public static String checkGameState(char[][] g) {
        int xCount = 0, oCount = 0;
        for (char[] r : g)
            for (char c : r) {
                if (c == 'X') xCount++;
                else if (c == 'O') oCount++;
            }

        boolean xWin = win(g, 'X');
        boolean oWin = win(g, 'O');

        if ((xWin && oWin) || Math.abs(xCount - oCount) > 1)
            return "Impossible";
        if (xWin) return "X wins";
        if (oWin) return "O wins";
        if (xCount + oCount == 9) return "Draw";
        return "Game not finished";
    }

    public static boolean win(char[][] g, char p) {
        for (int i = 0; i < 3; i++) {
            if ((g[i][0] == p && g[i][1] == p && g[i][2] == p) ||
                    (g[0][i] == p && g[1][i] == p && g[2][i] == p))
                return true;
        }
        return (g[0][0] == p && g[1][1] == p && g[2][2] == p) ||
                (g[0][2] == p && g[1][1] == p && g[2][0] == p);
    }
}
