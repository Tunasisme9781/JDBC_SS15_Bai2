import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderManager implements Manage<Order> {
    private final Scanner sc = new Scanner(System.in);
    private final List<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {
        item.inputData(sc, orders);
        orders.add(item);
        System.out.println("Thêm đơn hàng thành công!");
    }

    @Override
    public void update(int index, Order item) {
        if (orders.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            Order order = findOrderById();
            if (order != null) {
                order.inputData(sc);
                System.out.println("Cập nhật đơn hàng thành công!");
            }
        }
    }

    @Override
    public void delete(int index) {
        if (orders.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            Order order = findOrderById();
            if (order != null) {
                orders.remove(order);
                System.out.println("Xóa đơn hàng thành công!");
            }
        }
    }

    @Override
    public void display() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng trống!");
            return;
        }
        System.out.println("========== DANH SÁCH ĐƠN HÀNG ==========");
        for (Order order : orders) {
            order.displayData();
        }
    }

    private Order findOrderById() {
        boolean isValid;
        do {
            isValid = true;
            System.out.print("Nhập mã đơn hàng: ");
            String orderId = sc.nextLine();
            if (orderId.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống! Nhập lại.");
                isValid = false;
                continue;
            }
            for (Order order : orders) {
                if (order.getOrderId().equals(orderId)) {
                    return order;
                }
            }
            System.out.println("Mã đơn hàng không tồn tại! Nhập lại.");
            isValid = false;
        } while (!isValid);
        return null;
    }

    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        boolean running = true;

        do {
            System.out.println("************** MENU QUẢN LÝ ĐƠN HÀNG **************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(manager.sc.nextLine());
                switch (choice) {
                    case 1:
                        manager.add(new Order());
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
