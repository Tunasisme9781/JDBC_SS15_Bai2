import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhập một số nguyên: ");
            int number = sc.nextInt();

            if (number <= 0) {
                throw new IllegalArgumentException("Số phải lớn hơn 0.");
            }

            if (isPrime(number)) {
                System.out.println(number + " là số nguyên tố.");
            } else {
                System.out.println(number + " không phải là số nguyên tố.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Bạn phải nhập một số nguyên.");

        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}