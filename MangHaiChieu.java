import java.util.Scanner;

public class MangHaiChieu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập kích thước của ma trận vuông (n x n): ");
        int n = scanner.nextInt();

        double[][] matrix = new double[n][n];

        System.out.println("Nhập các phần tử cho ma trận:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Phần tử tại [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextDouble();
            }
        }

        double diagonalSum = 0;

        for (int i = 0; i < n; i++) {
            diagonalSum += matrix[i][i];
        }

        System.out.println("\nMa trận bạn đã nhập:");
        printMatrix(matrix);

        System.out.println("----------------------------------------------");
        System.out.println("Tổng các phần tử trên đường chéo chính là: " + diagonalSum);

        scanner.close();
    }

    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double cell : row) {
                System.out.printf("%8.2f ", cell);
            }
            System.out.println();
        }
    }
}
