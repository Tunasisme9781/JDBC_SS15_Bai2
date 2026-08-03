import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final MovieManager<Movie> manager = new MovieManager<>();

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Chọn chức năng: ");
            System.out.println();

            switch (choice) {
                case 1 -> addMovie();
                case 2 -> updateMovie();
                case 3 -> deleteMovie();
                case 4 -> displayMovies();
                case 5 -> searchByTitle();
                case 6 -> filterByRating();
                case 7 -> System.out.println("Thoát chương trình.");
                default -> {
                    if (choice != 7) {
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 7.");
                    }
                }
            }
            System.out.println();
        } while (choice != 7);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("===== QUẢN LÝ PHIM =====");
        System.out.println("1. Thêm phim mới");
        System.out.println("2. Sửa phim");
        System.out.println("3. Xóa phim");
        System.out.println("4. Hiển thị phim");
        System.out.println("5. Tìm kiếm phim theo tên");
        System.out.println("6. Lọc phim theo rating (> 8.0)");
        System.out.println("7. Thoát");
    }

    private static void addMovie() {
        System.out.println("--- THÊM PHIM MỚI ---");
        try {
            int id = readInt("Nhập id: ");
            if (manager.findById(id) != null) {
                System.out.println("Id đã tồn tại!");
                return;
            }

            System.out.print("Nhập tên phim: ");
            String title = sc.nextLine();

            System.out.print("Nhập đạo diễn: ");
            String director = sc.nextLine();

            LocalDate releaseDate = readDate("Nhập ngày phát hành (yyyy-MM-dd): ");
            double rating = readDouble("Nhập rating: ");

            Movie movie = new Movie(id, title, director, releaseDate, rating);
            manager.add(movie);
            System.out.println("Thêm phim thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Dữ liệu số không hợp lệ!");
        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Ngày phát hành không đúng định dạng yyyy-MM-dd!");
        }
    }

    private static void updateMovie() {
        System.out.println("--- SỬA PHIM ---");
        try {
            int id = readInt("Nhập id phim cần sửa: ");
            Movie movie = manager.findById(id);
            if (movie == null) {
                System.out.println("Không tìm thấy phim với id = " + id);
                return;
            }

            System.out.print("Nhập tên phim mới: ");
            movie.setTitle(sc.nextLine());

            System.out.print("Nhập đạo diễn mới: ");
            movie.setDirector(sc.nextLine());

            LocalDate releaseDate = readDate("Nhập ngày phát hành mới (yyyy-MM-dd): ");
            movie.setReleaseDate(releaseDate);

            double rating = readDouble("Nhập rating mới: ");
            movie.setRating(rating);

            System.out.println("Cập nhật phim thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Dữ liệu số không hợp lệ!");
        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Ngày phát hành không đúng định dạng yyyy-MM-dd!");
        }
    }

    private static void deleteMovie() {
        System.out.println("--- XÓA PHIM ---");
        try {
            int id = readInt("Nhập id phim cần xóa: ");
            if (manager.removeById(id)) {
                System.out.println("Xóa phim thành công!");
            } else {
                System.out.println("Không tìm thấy phim với id = " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Id phải là số nguyên!");
        }
    }

    private static void displayMovies() {
        System.out.println("--- DANH SÁCH PHIM ---");
        if (manager.isEmpty()) {
            System.out.println("Danh sách phim trống.");
            return;
        }

        printTableHeader();
        for (Movie movie : manager.getAll()) {
            System.out.println(movie);
        }
    }

    private static void searchByTitle() {
        System.out.println("--- TÌM KIẾM PHIM THEO TÊN ---");
        System.out.print("Nhập tên phim: ");
        String title = sc.nextLine();

        Movie movie = manager.findByTitle(title);
        if (movie == null) {
            System.out.println("Không tìm thấy phim");
        } else {
            printTableHeader();
            System.out.println(movie);
        }
    }

    private static void filterByRating() {
        System.out.println("--- LỌC PHIM THEO RATING (> 8.0) ---");
        ArrayList<Movie> filtered = manager.filterByRating(8.0);

        if (filtered.isEmpty()) {
            System.out.println("Không có phim nào có rating > 8.0");
        } else {
            printTableHeader();
            for (Movie movie : filtered) {
                System.out.println(movie);
            }
        }
    }

    private static void printTableHeader() {
        System.out.println(String.format("| %-4s | %-20s | %-15s | %-12s | %-5s |",
                "ID", "Tên phim", "Đạo diễn", "Ngày PH", "Rating"));
        System.out.println("|------|----------------------|-----------------|--------------|-------|");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        String input = sc.nextLine();
        return Integer.parseInt(input.trim());
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        String input = sc.nextLine();
        return Double.parseDouble(input.trim());
    }

    private static LocalDate readDate(String prompt) {
        System.out.print(prompt);
        String input = sc.nextLine();
        return LocalDate.parse(input.trim());
    }
}
