package cms;
import java.io.*;
import java.util.*;
public class Customer {
    private int customerId;
    private String customerName;
    private String emailId;
    private String phoneNo;
    private String address;

    public Customer(int customerId, String customerName, String emailId,
                    String phoneNo, String address) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.emailId = emailId;
        this.phoneNo = phoneNo;
        this.address = address;
    }

    public void registerCustomer() {
        System.out.println("Customer Registered Successfully!");
    }

    public void placeOrder(Order order) {
        System.out.println("Order placed successfully. Order ID: " + order.getOrderId());
    }

    public void makePayment(Payment payment) {
        payment.start(); // CO3: Thread Creation
    }

    public String getCustomerDetails() {
        return "Customer ID: " + customerId +
               "\nName: " + customerName +
               "\nEmail: " + emailId +
               "\nPhone: " + phoneNo +
               "\nAddress: " + address;
    }
    public void compareName(String otherName) {
        if (customerName.equalsIgnoreCase(otherName)) {
            System.out.println("Same customer name.");
        } else {
            System.out.println("Different customer name.");
        }
    }

    public void tokenizeAddress() {
        StringTokenizer st = new StringTokenizer(address, " ");
        System.out.println("Address tokens:");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }
}
