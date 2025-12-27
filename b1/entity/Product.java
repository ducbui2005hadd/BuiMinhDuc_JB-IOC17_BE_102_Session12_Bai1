package b1.entity;
import java.util.List;
import java.util.Scanner;
public class Product {
    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;
    private static int idCounter = 1;
    public Product() {
        this.productId = idCounter++;
    }
    public Product(int productId, String productName, float price, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }
    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public float getPrice() {
        return price;
    }
    public void setPrice(float price) {
        this.price = price;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void inputData(Scanner scanner, List<Product> listProduct) {
        boolean isNameValid = false;
        do {
            System.out.println("Nhập tên sản phẩm (10-50 ký tự):");
            this.productName = scanner.nextLine().trim();
            if (this.productName.length() >= 10 && this.productName.length() <= 50) {
                boolean isExist = false;
                if (listProduct != null) {
                    for (Product p : listProduct) {
                        if (p.getProductName().equalsIgnoreCase(this.productName)) {
                            isExist = true;
                            break;
                        }
                    }
                }
                if (isExist) {
                    System.err.println("Tên sản phẩm đã tồn tại. Vui lòng nhập tên khác.");
                } else {
                    isNameValid = true;
                }
            } else {
                System.err.println("Tên sản phẩm phải có độ dài từ 10 đến 50 ký tự.");
            }
        } while (!isNameValid);
        boolean isPriceValid = false;
        do {
            try {
                System.out.println("Nhập giá sản phẩm (> 0):");
                this.price = Float.parseFloat(scanner.nextLine());
                if (this.price > 0) {
                    isPriceValid = true;
                } else {
                    System.err.println("Giá sản phẩm phải lớn hơn 0.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Giá phải là một số thực.");
            }
        } while (!isPriceValid);
        System.out.println("Nhập loại sản phẩm:");
        this.category = scanner.nextLine();
        boolean isQtyValid = false;
        do {
            try {
                System.out.println("Nhập số lượng tồn kho (>= 0):");
                this.quantity = Integer.parseInt(scanner.nextLine());
                if (this.quantity >= 0) {
                    isQtyValid = true;
                } else {
                    System.err.println("Số lượng phải lớn hơn hoặc bằng 0.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Số lượng phải là số nguyên.");
            }
        } while (!isQtyValid);
    }
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-20s | Price: %-10.2f | Category: %-15s | Qty: %d",
                productId, productName, price, category, quantity);
    }
}