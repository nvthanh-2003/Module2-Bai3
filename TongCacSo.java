import java.util.Scanner;

public class TongCacSo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Khởi tạo Ma trận ---");
        System.out.print("Nhập số lượng hàng: ");
        int rows = scanner.nextInt();
        System.out.print("Nhập số lượng cột: ");
        int cols = scanner.nextInt();

        double[][] matrix = new double[rows][cols];

        System.out.println("Nhập các giá trị cho ma trận:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Phần tử tại [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("\nMa trận hiện tại:");
        printMatrix(matrix);

        int columnIndex;
        while (true) {
            System.out.print("\nBạn muốn tính tổng của cột mấy (từ 0 đến " + (cols - 1) + "): ");
            columnIndex = scanner.nextInt();

            if (columnIndex >= 0 && columnIndex < cols) {
                break;
            } else {
                System.out.println("Chỉ số cột không hợp lệ. Vui lòng nhập lại.");
            }
        }

        double totalSum = 0;
        for (int i = 0; i < rows; i++) {
            totalSum += matrix[i][columnIndex];
        }

        System.out.println("----------------------------------------------");
        System.out.println("Tổng các phần tử của cột " + columnIndex + " là: " + totalSum);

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
