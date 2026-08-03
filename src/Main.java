import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> validPhones = new ArrayList<>();
        ArrayList<String> invalidPhones = new ArrayList<>();

        System.out.print("Nhập các số điện thoại (cách nhau bằng dấu phẩy): ");
        String input = sc.nextLine();

        String[] phones = input.split(",");

        for (String phone : phones) {

            phone = phone.trim();

            try {
                InvalidPhoneNumberLengthException.validatePhone(phone);
                validPhones.add(phone);

            } catch (InvalidPhoneNumberLengthException e) {
                invalidPhones.add(phone + " -> " + e.getMessage());
            }
        }

        System.out.println("\n===== DANH SÁCH HỢP LỆ =====");
        for (String phone : validPhones) {
            System.out.println(phone);
        }

        System.out.println("\n===== DANH SÁCH KHÔNG HỢP LỆ =====");
        for (String phone : invalidPhones) {
            System.out.println(phone);
        }

        sc.close();
    }
}