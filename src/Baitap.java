import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Baitap {
    public static List<Product> list = new ArrayList<Product>();
    public void removeOutOfStock(List<Product> cart){
        Iterator<Product> it = cart.iterator();
        while(it.hasNext()){
            Product product = it.next();
            if(product.getQuantity() == 0){
                it.remove();
            }
        }
    }

}
/*
* Bài cũ lỗi do vòng for each không cho phép thay đổi List trong khi đang duyệt vòng for cho nên sau khi xóa và duyệt vòng tiếp theo thì danh sách đã
* bị thay đổi dẫn tới lỗi.
*
* Bài mới đã sửa lỗi đó bằng cách dùng Iterator dùng hasNext() kiểm tra còn phần tử tiếp theo duyệt hay không
* dùng next() lấy phần tử tiếp và remove để xóa an toàn
* */