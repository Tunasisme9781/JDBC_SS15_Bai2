import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Baitap {

    private Map<String, Product> productMap = new HashMap<>();

    public void loadData(List<Product> products) {
        for (Product p : products) {
            productMap.put(p.getBarcode(), p);
        }
    }

    public Product findByBarcode(String barcode) {
        Product product = productMap.get(barcode);

        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không tồn tại!");
        }

        return product;
    }
}