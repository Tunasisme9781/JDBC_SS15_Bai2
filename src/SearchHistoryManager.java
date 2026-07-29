import java.util.LinkedList;

public class SearchHistoryManager {

    private static final int MAX_SIZE = 5;
    private LinkedList<String> searchHistory = new LinkedList<>();

    public void addSearchKeyword(String keyword) {

        // Bỏ qua chuỗi rỗng hoặc chỉ chứa khoảng trắng
        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }

        keyword = keyword.trim();

        // Nếu đã tồn tại thì xóa vị trí cũ
        searchHistory.remove(keyword);

        // Thêm vào đầu danh sách
        searchHistory.addFirst(keyword);

        // Nếu vượt quá 5 phần tử thì xóa cuối
        if (searchHistory.size() > MAX_SIZE) {
            searchHistory.removeLast();
        }
    }

    public void displayHistory() {
        System.out.println("Lịch sử tìm kiếm:");
        for (String keyword : searchHistory) {
            System.out.println(keyword);
        }
    }

    public static void main(String[] args) {

        SearchHistoryManager manager = new SearchHistoryManager();

        manager.addSearchKeyword("Laptop");
        manager.addSearchKeyword("Điện thoại");
        manager.addSearchKeyword("Tai nghe");
        manager.addSearchKeyword("Chuột");
        manager.addSearchKeyword("Bàn phím");

        manager.displayHistory();

        System.out.println("----------------");

        // Tìm lại từ khóa cũ
        manager.addSearchKeyword("Tai nghe");
        manager.displayHistory();

        System.out.println("----------------");

        // Thêm từ khóa mới (vượt quá 5)
        manager.addSearchKeyword("Màn hình");
        manager.displayHistory();

        System.out.println("----------------");

        // Chuỗi rỗng và khoảng trắng sẽ bị bỏ qua
        manager.addSearchKeyword("   ");
        manager.addSearchKeyword("");
        manager.displayHistory();
    }
}