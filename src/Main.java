import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> validNumbers = new ArrayList<>();

        int validCount = 0;
        int invalidCount = 0;

        System.out.println("Nhập các chuỗi (gõ exit để kết thúc):");

        while (true) {
            System.out.print("Nhập chuỗi: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                int number = Integer.parseInt(input);
                validNumbers.add(number);
                validCount++;
            } catch (NumberFormatException e) {
                invalidCount++;
                System.out.println("Chuỗi \"" + input + "\" không phải số nguyên hợp lệ.");
            }
        }

        System.out.println("\n===== KẾT QUẢ =====");
        System.out.println("Số chuỗi hợp lệ: " + validCount);
        System.out.println("Số chuỗi không hợp lệ: " + invalidCount);
        System.out.println("Danh sách số nguyên hợp lệ: " + validNumbers);

        sc.close();
    }
}