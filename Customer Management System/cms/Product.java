package cms;
public class Product {
    private int productId;
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(int productId, String productName, double price, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public double getPrice() {
        return price;
    }

    public String getProductDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Product ID: ").append(productId)
          .append("\nName: ").append(productName)
          .append("\nPrice: ").append(price)
          .append("\nStock: ").append(stockQuantity);
        return sb.toString();
    }
}
