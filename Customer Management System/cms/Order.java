package cms;
import java.util.*;
public class Order {
    private int orderId;
    private double totalPrice;
    private String status;
    private List<Product> products;

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>(); // CO3: List
        this.status = "Created";
    }

    public void addProduct(Product product) {
        products.add(product);
        calculateTotalPrice();
        System.out.println("Product added.");
    }

    public double calculateTotalPrice() {
        totalPrice = 0;

        Iterator<Product> it = products.iterator();
        while (it.hasNext()) {
            totalPrice += it.next().getPrice();
        }
        return totalPrice;
    }
    public void sortProductsByPrice() {
        Collections.sort(products, Comparator.comparingDouble(Product::getPrice));
    }

   public String getOrderDetails() {

    String details = "Order ID: " + orderId + "\n";

    details += "Products:\n";

    for(Product p : products){
        details += p.getProductDetails() + "\n\n";
    }

    details += "Total Price: " + totalPrice + "\n";
    details += "Status: " + status;

    return details;
}

    public int getOrderId() {
        return orderId;
    }
}
