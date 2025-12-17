import java.util.Arrays;
import java.util.Scanner;

public class XoaPhanTu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Bước 1: Khai báo và khởi tạo mảng số nguyên gồm N phần tử
        int[] array = {10, 4, 6, 7, 8, 6, 0, 0, 0, 0};
        System.out.println("Mảng ban đầu: " + Arrays.toString(array));

        // Bước 2: Nhập X là phần tử cần xóa
        System.out.print("Nhập phần tử cần xóa (X): ");
        int X = scanner.nextInt();

        // Bước 3: Tìm X xem có xuất hiện trong mảng không
        int index_del = -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == X) {
                index_del = i; // Chỉ ra vị trí của X
                break; // Tìm thấy phần tử đầu tiên thì dừng
            }
        }

        // Bước 4: Thực hiện xoá phần tử X khỏi mảng
        if (index_del != -1) {
            System.out.println("Tìm thấy " + X + " tại vị trí (index): " + index_del);

            // Việc xoá thực chất là ghi đè phần tử đằng sau lên phần tử cần xoá
            for (int i = index_del; i < array.length - 1; i++) {
                array[i] = array[i + 1];
            }

            // Gán phần tử cuối cùng bằng 0 (như trong hình minh họa)
            array[array.length - 1] = 0;

            System.out.println("Mảng sau khi xóa: " + Arrays.toString(array));
        } else {
            System.out.println("Phần tử " + X + " không tồn tại trong mảng.");
        }

        scanner.close();
    }
}

