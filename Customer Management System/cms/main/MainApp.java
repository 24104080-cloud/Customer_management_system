package cms.main;
import java.util.Scanner;
import cms.*;
public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Customer[] customers = new Customer[100]; 
        System.out.println("Enter Customer Details:");
        System.out.print("ID: ");
        int cid = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String cname = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();

        Customer customer = new Customer(cid, cname, email, phone, address);
        customers[0] = customer;
        customer.registerCustomer();

        System.out.print("Enter Order ID: ");
        int oid = sc.nextInt();
        Order order = new Order(oid);
        int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Order Details");
            System.out.println("3. Make Payment");
            System.out.println("4. View Customer Details");
            System.out.println("5. Save Order to File");
            System.out.println("6. Read Orders from File");
            System.out.println("7. Compare Customer Name");
            System.out.println("8. Tokenize Address");
            System.out.println("9. Sort Products");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Product ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Product Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stock = sc.nextInt();

                    Product product = new Product(pid, pname, price, stock);
                    order.addProduct(product);
                    break;

                case 2:
                    System.out.println(order.getOrderDetails());
                    break;

                case 3:
                    System.out.print("Payment ID: ");
                    int payId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Payment Method: ");
                    String method = sc.nextLine();

                    Payment payment = new Payment(payId, method, order.calculateTotalPrice());
                    customer.makePayment(payment);

                    try {
                        payment.join(); 
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println(payment.generateReceipt());
                    break;
                case 4:
                    System.out.println(customer.getCustomerDetails());
                    break;

                case 5:
                    FileManager.saveOrderDetails(order);
                    break;

                case 6:
                    FileManager.readOrders();
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Enter name to compare: ");
                    String otherName = sc.nextLine();
                    customer.compareName(otherName);
                    break;

                case 8:
                    customer.tokenizeAddress();
                    break;

                case 9:
                   
                   order.sortProductsByPrice();
                   System.out.println("Products sorted by price:");
                   System.out.println(order.getOrderDetails());
                   break;
                case 10:
                    System.out.println("Thank you! Program Ended.");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
} 
while (choice != 10);
 sc.close();
    }
}
