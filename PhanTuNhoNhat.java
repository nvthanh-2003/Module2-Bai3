import java.util.Arrays;
import java.util.Scanner;

public class PhanTuNhoNhat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử của mảng: ");
        int SIZE = scanner.nextInt();
        int[] array = new int[SIZE];

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        int min = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }

        System.out.println("\n-----------------------------------------");
        System.out.println("Mảng bạn đã nhập: " + Arrays.toString(array));
        System.out.println("Giá trị nhỏ nhất trong mảng là: " + min);

        scanner.close();
    }
}
