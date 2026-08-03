import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 1000000;
        double minBalance = 50000;

        try {
            System.out.print("Nhập số tiền cần rút: ");
            double withdraw = sc.nextDouble();

            if (withdraw > balance) {
                throw new IllegalArgumentException("Số tiền rút vượt quá số dư!");
            }

            if (balance - withdraw < minBalance) {
                throw new IllegalArgumentException("Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            }

            balance -= withdraw;

            System.out.println("Rút tiền thành công!");
            System.out.println("Số tiền đã rút: " + withdraw + " đồng");
            System.out.println("Số dư còn lại: " + balance + " đồng");

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}