package b1.business;
import b1.entity.Product;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class ProductBusiness {
    private static ArrayList<Product> products = new ArrayList<>();
    public static void addProduct(Scanner scanner) {
        System.out.println("Nhập số lượng sản phẩm muốn thêm:");
        int n = 0;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Vui lòng nhập số nguyên.");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Nhập thông tin cho sản phẩm thứ " + (i + 1) + ":");
            Product product = new Product();
            // Gọi inputData và truyền list products để check trùng tên
            product.inputData(scanner, products);
            products.add(product);
            System.out.println("Đã thêm sản phẩm thành công!");
        }
    }
    public static void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
        } else {
            System.out.println("--- DANH SÁCH SẢN PHẨM ---");
            for (Product p : products) {
                System.out.println(p.toString());
            }
        }
    }
    public static void updateProduct(Scanner scanner) {
        System.out.println("Nhập mã sản phẩm cần cập nhật:");
        int idToUpdate;
        try {
            idToUpdate = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Mã sản phẩm phải là số.");
            return;
        }
        Product foundProduct = findById(idToUpdate);
        if (foundProduct != null) {
            System.out.println("Thông tin cũ: " + foundProduct);
            System.out.println("Nhập tên mới (Enter để giữ nguyên):");
            String newName = scanner.nextLine().trim();
            if (!newName.isEmpty()) {
                // Check trùng tên nếu đổi tên
                boolean isDuplicate = false;
                for (Product p : products) {
                    if (p.getProductId() != idToUpdate && p.getProductName().equalsIgnoreCase(newName)) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (!isDuplicate && newName.length() >= 10 && newName.length() <= 50) {
                    foundProduct.setProductName(newName);
                } else if (isDuplicate) {
                    System.err.println("Tên đã tồn tại, không cập nhật tên.");
                } else {
                    System.err.println("Tên không đúng định dạng (10-50 ký tự), không cập nhật tên.");
                }
            }
            System.out.println("Nhập giá mới (Enter để giữ nguyên):");
            String newPriceStr = scanner.nextLine();
            if (!newPriceStr.isEmpty()) {
                try {
                    float newPrice = Float.parseFloat(newPriceStr);
                    if (newPrice > 0) foundProduct.setPrice(newPrice);
                } catch (NumberFormatException e) {
                    System.err.println("Giá không hợp lệ, giữ nguyên giá cũ.");
                }
            }
            System.out.println("Nhập danh mục mới (Enter để giữ nguyên):");
            String newCategory = scanner.nextLine();
            if (!newCategory.isEmpty()) {
                foundProduct.setCategory(newCategory);
            }
            System.out.println("Nhập số lượng mới (Enter để giữ nguyên):");
            String newQtyStr = scanner.nextLine();
            if (!newQtyStr.isEmpty()) {
                try {
                    int newQty = Integer.parseInt(newQtyStr);
                    if (newQty >= 0) foundProduct.setQuantity(newQty);
                } catch (NumberFormatException e) {
                    System.err.println("Số lượng không hợp lệ, giữ nguyên.");
                }
            }

            System.out.println("Cập nhật hoàn tất!");
        } else {
            System.err.println("Không tìm thấy mã sản phẩm.");
        }
    }
    public static void deleteProduct(Scanner scanner) {
        System.out.println("Nhập mã sản phẩm cần xóa:");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Product foundProduct = findById(id);
            if (foundProduct != null) {
                products.remove(foundProduct);
                System.out.println("Đã xóa sản phẩm có mã " + id);
            } else {
                System.err.println("Không tìm thấy sản phẩm để xóa.");
            }
        } catch (NumberFormatException e) {
            System.err.println("Mã sản phẩm không hợp lệ.");
        }
    }

    // 5. Tìm kiếm sản phẩm theo tên (gần đúng)
    public static void searchByName(Scanner scanner) {
        System.out.println("Nhập tên sản phẩm cần tìm:");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
        for (Product p : products) {
            if (p.getProductName().toLowerCase().contains(keyword)) {
                System.out.println(p.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm nào chứa từ khóa: " + keyword);
        }
    }
    public static void sortByPriceAsc() {
        Collections.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Float.compare(p1.getPrice(), p2.getPrice());
            }
        });
        System.out.println("Đã sắp xếp theo giá tăng dần.");
        displayProducts();
    }
    public static void sortByQuantityDesc() {
        Collections.sort(products, (p1, p2) -> Integer.compare(p2.getQuantity(), p1.getQuantity()));
        System.out.println("Đã sắp xếp theo số lượng giảm dần.");
        displayProducts();
    }
    private static Product findById(int id) {
        for (Product p : products) {
            if (p.getProductId() == id) {
                return p;
            }
        }
        return null;
    }
}