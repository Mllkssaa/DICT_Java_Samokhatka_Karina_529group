package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {

    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args){

        while(true){
            System.out.println("""
                    1. Add Matrix
                    2. Multiply matrix by a constant
                    3. Multiply matrices
                    4. Exit""");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch(choice){
                case 1 -> add();
                case 2 -> multiplyConstant();
                case 3 -> multiplyMatrices();
                case 4 -> { return; }
                default -> System.out.println("Invalid input!");
            }

        }
    }

    private static void add(){
        int n1 = sc.nextInt(), m1 = sc.nextInt();
        double[][] A = readMatrix(n1, m1);

        int n2 = sc.nextInt(), m2 = sc.nextInt();
        double[][] B = readMatrix(n2, m2);

        if (n1 != n2 || m1 != m2){
            System.out.println("Invalid input!");
            return;
        }

        double[][] C = new double[n1][m1];

        for (int i = 0; i < n1; i++)
            for (int j = 0; j < m1; j++)
                C[i][j] = A[i][j] + B[i][j];

        System.out.println("The result is: ");
        printMatrix(C);
    }

    private static void multiplyConstant(){
        int n = sc.nextInt(), m = sc.nextInt();
        double[][] A = readMatrix(n, m);

        double constant = sc.nextDouble();

        double[][] C = new double[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                C[i][j] = A[i][j] * constant;

        System.out.println("The result is: ");
        printMatrix(C);
    }

    private static void multiplyMatrices(){
        int n1 = sc.nextInt(), m1 = sc.nextInt();
        double[][] A = readMatrix(n1, m1);

        int n2 = sc.nextInt(), m2 = sc.nextInt();
        double[][] B = readMatrix(n2, m2);

        if (m1 != n2) {
            System.out.println("Invalid input!");
            return;
        }

        double[][] C = new double[n1][m2];
        for (int i = 0; i < n1; i++)
            for (int j = 0; j < m2; j++)
                for (int k = 0; k < m1; k++)
                    C[i][j] += A[i][k] * B[k][j];

        System.out.println("The result is: ");
        printMatrix(C);
    }

    private static double[][] readMatrix(int n, int m) {
        double[][] A = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                A[i][j] = sc.nextDouble();
        return A;
    }

    private static void printMatrix(double[][] arr) {
        for (double[] row : arr) {
            for (double v : row)
                System.out.print(v + " ");
            System.out.println();
        }
    }
}
