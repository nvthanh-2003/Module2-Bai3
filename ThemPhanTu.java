import java.util.Arrays;
import java.util.Scanner;

public class ThemPhanTu {
    public static void main(String[] args) {
        int[] array = {10, 4, 6, 7, 8, 0, 0, 0, 0, 0}; // Khởi tạo mảng
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số cần chèn (X): ");
        int X = scanner.nextInt();
        System.out.print("Nhập vị trí index cần chèn: ");
        int index = scanner.nextInt();

        // Kiểm tra điều kiện index
        if (index <= -1 || index >= array.length - 1) {
            System.out.println("Không chèn được phần tử vào mảng.");
        } else {
            // Dịch chuyển phần tử về phía sau
            for (int i = array.length - 1; i > index; i--) {
                array[i] = array[i - 1];
            }
            array[index] = X; // Gán X vào vị trí index
            System.out.println("Mảng sau khi chèn: " + Arrays.toString(array));
        }
    }
}
