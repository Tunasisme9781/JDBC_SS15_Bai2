import java.util.List;
import java.util.Scanner;

public class Order {
    private String orderId;
    private String customerName;

    public Order() {
    }

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void inputData(Scanner sc, List<Order> orders) {
        boolean isValid;
        do {
            isValid = true;
            System.out.print("Nhập mã đơn hàng: ");
            String id = sc.nextLine();
            if (id.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống! Nhập lại.");
                isValid = false;
                continue;
            }
            for (Order order : orders) {
                if (order.getOrderId().equals(id)) {
                    System.out.println("Mã đơn hàng đã tồn tại! Nhập lại.");
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                this.orderId = id;
            }
        } while (!isValid);

        inputCustomerName(sc);
    }

    public void inputData(Scanner sc) {
        inputCustomerName(sc);
    }

    private void inputCustomerName(Scanner sc) {
        boolean isValid;
        do {
            isValid = true;
            System.out.print("Nhập tên khách hàng: ");
            String name = sc.nextLine();
            if (name.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống! Nhập lại.");
                isValid = false;
            } else {
                this.customerName = name;
            }
        } while (!isValid);
    }

    public void displayData() {
        System.out.printf("Mã đơn hàng: %s, Tên khách hàng: %s%n", orderId, customerName);
    }
}
