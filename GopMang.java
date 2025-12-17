import java.util.Arrays;
import java.util.Scanner;

public class GopMang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập kích thước mảng 1: ");
        int size1 = scanner.nextInt();
        int[] array1 = new int[size1];

        System.out.print("Nhập kích thước mảng 2: ");
        int size2 = scanner.nextInt();
        int[] array2 = new int[size2];

        System.out.println("--- Nhập phần tử mảng 1 ---");
        for (int i = 0; i < array1.length; i++) {
            System.out.print("Mảng 1 [" + i + "] = ");
            array1[i] = scanner.nextInt();
        }

        System.out.println("--- Nhập phần tử mảng 2 ---");
        for (int i = 0; i < array2.length; i++) {
            System.out.print("Mảng 2 [" + i + "] = ");
            array2[i] = scanner.nextInt();
        }

        int[] array3 = new int[array1.length + array2.length];

        for (int i = 0; i < array1.length; i++) {
            array3[i] = array1[i];
        }

        for (int j = 0; j < array2.length; j++) {
            array3[array1.length + j] = array2[j];
        }

        System.out.println("\n--- Kết quả sau khi gộp ---");
        System.out.println("Mảng 1: " + Arrays.toString(array1));
        System.out.println("Mảng 2: " + Arrays.toString(array2));
        System.out.println("Mảng 3 (sau khi gộp): " + Arrays.toString(array3));

        scanner.close();
    }
}
