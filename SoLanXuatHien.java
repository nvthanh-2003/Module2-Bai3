import java.util.Scanner;

public class SoLanXuatHien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String str = "Chương trình học lập trình Java tại hệ thống";
        System.out.println("Chuỗi cho trước: \"" + str + "\"");

        System.out.print("Nhập vào một ký tự để đếm: ");
        char inputChar = scanner.next().charAt(0);

        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == inputChar) {
                count++;
            }
        }

        System.out.println("----------------------------------------------");
        System.out.println("Số lần xuất hiện của ký tự '" + inputChar + "' trong chuỗi là: " + count);

        scanner.close();
    }
}
