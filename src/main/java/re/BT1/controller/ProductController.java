package re.BT1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
//Phương thức `getHotProducts()` không trả về JSON hợp lệ vì đang sử dụng `products.toString()` để chuyển
// danh sách sản phẩm thành chuỗi. Tuy nhiên, `toString()` chỉ tạo ra chuỗi mô tả object chứ không phải dữ liệu JSON,
// nên client không thể parse được dữ liệu nhận về.
//
//Ngoài ra, phương thức đang trả về kiểu `String` nên Spring Boot hiểu đây là văn bản thuần (plain text)
// và không kích hoạt cơ chế tự động chuyển đổi object Java sang JSON. Vì vậy, thay vì trả về `String`,
// cần trả trực tiếp `List<Product>` để Spring Boot tự động serialize dữ liệu thành JSON hợp lệ cho client sử dụng.
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {
        private String id;
        private String name;
        private double price;

        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    @GetMapping("/hot")
    public List<Product> getHotProducts() {

        List<Product> products = new ArrayList<>();

        products.add(
                new Product("HP001", "Áo thun 'Code is Life'", 199000)
        );

        products.add(
                new Product("HP002", "Móc khóa 'Bug Free'", 99000)
        );

        return products;
    }
}
