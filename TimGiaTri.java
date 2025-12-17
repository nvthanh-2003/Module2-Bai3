import java.util.Scanner;

public class TimGiaTri {
    public static void main(String[] args) {
        String[] students = {"Christian", "Michael", "Camila", "Sienna", "Tanya", "Connor", "Zachariah", "Mallory", "Zoe", "Emily"};
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tên học sinh: ");
        String input_name = scanner.nextLine();

        boolean isExit = false;
        for (int i = 0; i < students.length; i++){
            if(students[i].equals(input_name)){
                System.out.println("Vị trí của học sinh trong danh sách " + input_name + "is: " + i);
                isExit = true;
                break;
            }
        }
        if  (!isExit) {
            System.out.println("Not found" + input_name + " in the list");
        }
    }
}
