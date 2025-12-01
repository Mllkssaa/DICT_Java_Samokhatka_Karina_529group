package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        double[][] A = new double[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                A[i][j] = sc.nextInt();

        double constant = sc.nextDouble();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print((A[i][j] * constant) + " ");
            }
            System.out.println();
        }
    }
}