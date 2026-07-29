import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvoiceManager implements Manage<Invoice> {
    private final Scanner sc = new Scanner(System.in);
    private final List<Invoice> invoices = new ArrayList<>();

    @Override
    public void add(Invoice item) {
        item.inputData(sc, invoices);
        invoices.add(item);
        System.out.println("Thêm hóa đơn thành công!");
    }

    @Override
    public void update(int index, Invoice item) {
        if (invoices.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            Invoice invoice = findInvoiceByCode();
            if (invoice != null) {
                invoice.inputData(sc);
                System.out.println("Cập nhật hóa đơn thành công!");
            }
        }
    }

    @Override
    public void delete(int index) {
        if (invoices.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            Invoice invoice = findInvoiceByCode();
            if (invoice != null) {
                invoices.remove(invoice);
                System.out.println("Xóa hóa đơn thành công!");
            }
        }
    }

    @Override
    public void display() {
        if (invoices.isEmpty()) {
            System.out.println("Danh sách hóa đơn trống!");
            return;
        }
        System.out.println("========== DANH SÁCH HÓA ĐƠN ==========");
        for (Invoice invoice : invoices) {
            invoice.displayData();
        }
    }

    private Invoice findInvoiceByCode() {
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
                    return inv;
                }
            }
            System.out.println("Mã hóa đơn không tồn tại! Nhập lại.");
            isValid = false;
        } while (!isValid);
        return null;
    }

    public static void main(String[] args) {
        InvoiceManager manager = new InvoiceManager();
        boolean running = true;

        do {
            System.out.println("************** MENU QUẢN LÝ HÓA ĐƠN **************");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(manager.sc.nextLine());
                switch (choice) {
                    case 1:
                        manager.add(new Invoice());
                        break;
                    case 2:
                        manager.update(0, null);
                        break;
                    case 3:
                        manager.delete(0);
                        break;
                    case 4:
                        manager.display();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Tạm biệt!");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
            }
        } while (running);
    }
}
