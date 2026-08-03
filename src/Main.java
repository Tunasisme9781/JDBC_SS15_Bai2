import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final SubjectManager<Subject> manager = new SubjectManager<>();

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Chọn chức năng: ");
            System.out.println();

            switch (choice) {
                case 1 -> manager.displaySubjects();
                case 2 -> addSubject();
                case 3 -> removeSubject();
                case 4 -> searchByName();
                case 5 -> filterByCredits();
                case 6 -> System.out.println("Thoát chương trình.");
                default -> {
                    if (choice != 6) {
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 6.");
                    }
                }
            }
            System.out.println();
        } while (choice != 6);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("===== QUẢN LÝ MÔN HỌC =====");
        System.out.println("1. Hiển thị danh sách môn học");
        System.out.println("2. Thêm môn học");
        System.out.println("3. Xóa môn học");
        System.out.println("4. Tìm kiếm môn học theo tên");
        System.out.println("5. Lọc môn học theo tín chỉ (> 3)");
        System.out.println("6. Thoát");
    }

    private static void addSubject() {
        System.out.println("--- THÊM MÔN HỌC ---");

        System.out.print("Nhập mã môn học: ");
        String code = sc.nextLine();

        if (manager.findByCode(code) != null) {
            System.out.println("Mã môn học đã tồn tại!");
            return;
        }

        System.out.print("Nhập tên môn học: ");
        String name = sc.nextLine();

        int credits = readValidCredits();

        System.out.print("Nhập ngày bắt đầu (dd/MM/yyyy): ");
        String startDate = sc.nextLine();

        Subject subject = new Subject(code, name, credits, startDate);
        manager.addSubject(subject);
        System.out.println("Thêm môn học thành công!");
    }

    private static int readValidCredits() {
        while (true) {
            try {
                int credits = readInt("Nhập số tín chỉ: ");
                InvalidCreditsException.validateCredits(credits);
                return credits;
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Số tín chỉ phải là số nguyên! Vui lòng nhập lại.");
            } catch (InvalidCreditsException e) {
                System.out.println("Lỗi: " + e.getMessage() + " Vui lòng nhập lại.");
            }
        }
    }

    private static void removeSubject() {
        System.out.println("--- XÓA MÔN HỌC ---");
        System.out.print("Nhập mã môn học cần xóa: ");
        String code = sc.nextLine();

        if (manager.removeSubject(code)) {
            System.out.println("Xóa môn học thành công!");
        } else {
            System.out.println("Không tìm thấy môn học với mã: " + code);
        }
    }

    private static void searchByName() {
        System.out.println("--- TÌM KIẾM MÔN HỌC THEO TÊN ---");
        System.out.print("Nhập tên môn học: ");
        String name = sc.nextLine();

        ArrayList<Subject> results = manager.searchByName(name);
        if (results.isEmpty()) {
            System.out.println("Không có môn học phù hợp");
        } else {
            System.out.println(String.format("| %-8s | %-25s | %-8s | %-12s |",
                    "Mã MH", "Tên môn học", "Tín chỉ", "Ngày bắt đầu"));
            System.out.println("|----------|---------------------------|----------|--------------|");
            for (Subject subject : results) {
                System.out.println(subject);
            }
        }
    }

    private static void filterByCredits() {
        System.out.println("--- LỌC MÔN HỌC THEO TÍN CHỈ (> 3) ---");
        manager.filterByCredits(3);
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        String input = sc.nextLine();
        return Integer.parseInt(input.trim());
    }
}
