import java.util.Scanner;

public class PhanTuLonNhat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Cấu hình Ma trận ---");
        System.out.print("Nhập số hàng (rows): ");
        int rows = scanner.nextInt();
        System.out.print("Nhập số cột (columns): ");
        int cols = scanner.nextInt();

        double[][] matrix = new double[rows][cols];

        System.out.println("Nhập các phần tử cho ma trận:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Phần tử tại [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextDouble();
            }
        }

        double maxValue = matrix[0][0];
        int maxRow = 0;
        int maxCol = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] > maxValue) {
                    maxValue = matrix[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }

        System.out.println("\n-----------------------------------------");
        System.out.println("Ma trận bạn đã nhập là:");
        printMatrix(matrix);
        System.out.println("-----------------------------------------");
        System.out.println("Phần tử lớn nhất trong ma trận là: " + maxValue);
        System.out.println("Tọa độ của nó là: [" + maxRow + "][" + maxCol + "]");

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
