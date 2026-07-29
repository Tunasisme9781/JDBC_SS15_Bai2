import java.util.List;
import java.util.Scanner;

public class Invoice {
    private String code;
    private double amount;

    public Invoice() {
    }

    public Invoice(String code, double amount) {
        this.code = code;
        this.amount = amount;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void inputData(Scanner sc, List<Invoice> invoices) {
        boolean isValid;
        do {
            isValid = true;
            System.out.print("Nhập mã hóa đơn: ");
            String invoiceCode = sc.nextLine();
            if (invoiceCode.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống! Nhập lại.");
                isValid = false;
                continue;
            }
            for (Invoice inv : invoices) {
                if (inv.getCode().equals(invoiceCode)) {
                    System.out.println("Mã hóa đơn đã tồn tại! Nhập lại.");
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                this.code = invoiceCode;
            }
        } while (!isValid);

        inputAmount(sc);
    }

    public void inputData(Scanner sc) {
        inputAmount(sc);
    }

    private void inputAmount(Scanner sc) {
        boolean isValid;
        do {
            isValid = true;
            try {
                System.out.print("Nhập số tiền: ");
                double invoiceAmount = Double.parseDouble(sc.nextLine());
                if (invoiceAmount < 0) {
                    System.out.println("Số tiền không hợp lệ!");
                    isValid = false;
                } else {
                    this.amount = invoiceAmount;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng số tiền!");
                isValid = false;
            }
        } while (!isValid);
    }

    public void displayData() {
        System.out.printf("Mã hóa đơn: %s, Số tiền: %,.0f%n", code, amount);
    }
}
