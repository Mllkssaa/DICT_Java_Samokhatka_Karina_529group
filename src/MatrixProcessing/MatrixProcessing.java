package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {

    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args){

        while(true){
            System.out.println("""
                    1. Add Matrices
                    2. Multiply matrix by a constant
                    3. Multiply matrices
                    4. Transpose matrix
                    5. Calculate a determinant
                    6. Inverse matrix
                    0. Exit""");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch(choice){
                case 1 -> add();
                case 2 -> multiplyConstant();
                case 3 -> multiplyMatrices();
                case 4 -> transposeMenu();
                case 5 -> determinantMenu();
                case 6 -> inverseMatrix();
                case 0 -> { return; }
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

    private static void transposeMenu() {
        System.out.println("""
            1. Main diagonal
            2. Side diagonal
            3. Vertical line
            4. Horizontal line""");
        System.out.print("Your choice: ");

        int type = sc.nextInt();

        int n = sc.nextInt();
        int m = sc.nextInt();
        double[][] A = readMatrix(n, m);

        double[][] result;

        switch (type) {
            case 1 -> result = transposeMain(A);
            case 2 -> result = transposeSide(A);
            case 3 -> result = transposeVertical(A);
            case 4 -> result = transposeHorizontal(A);
            default -> {
                System.out.println("Invalid input!");
                return;
            }
        }

        System.out.println("The result is:");
        printMatrix(result);
    }

    private static double[][] transposeMain(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[m][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                t[j][i] = a[i][j];

        return t;
    }

    private static double[][] transposeSide(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[m][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                t[m - j - 1][n - i - 1] = a[i][j];

        return t;
    }

    private static double[][] transposeVertical(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                t[i][m - j - 1] = a[i][j];

        return t;
    }

    private static double[][] transposeHorizontal(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                t[n - i - 1][j] = a[i][j];

        return t;
    }

    private static void determinantMenu() {
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n != m) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] A = readMatrix(n, m);

        double det = determinant(A);

        System.out.println("The result is:");
        System.out.println(det);
    }

    private static double determinant(double[][] a) {
        int n = a.length;

        // матриця 1×1
        if (n == 1)
            return a[0][0];

        // матриця 2×2
        if (n == 2)
            return a[0][0] * a[1][1] - a[0][1] * a[1][0];

        double det = 0;

        for (int col = 0; col < n; col++) {
            det += Math.pow(-1, col) * a[0][col] * determinant(minor(a, 0, col));
        }

        return det;
    }

    private static double[][] minor(double[][] a, int row, int col) {
        int n = a.length;
        double[][] m = new double[n - 1][n - 1];

        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;
                m[r][c++] = a[i][j];
            }
            r++;
        }

        return m;
    }

    private static void inverseMatrix() {
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n != m) {
            System.out.println("This matrix doesn't have an inverse.");
            return;
        }

        double[][] A = readMatrix(n, m);

        double det = determinant(A);

        if (det == 0) {
            System.out.println("This matrix doesn't have an inverse.");
            return;
        }

        double[][] adj = adjoint(A);

        double[][] inv = new double[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                inv[i][j] = adj[i][j] / det;

        System.out.println("The result is:");
        printMatrix(inv);
    }

    private static double[][] adjoint(double[][] a) {
        int n = a.length;
        double[][] adj = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                adj[j][i] = Math.pow(-1, i + j) * determinant(minor(a, i, j));
            }
        }

        return adj;
    }
}
