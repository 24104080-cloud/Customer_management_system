package cms;
public class Payment extends Thread {
    private int paymentId;
    private String paymentMethod;
    private double amount;
    private String paymentStatus;

    public Payment(int paymentId, String paymentMethod, double amount) {
        this.paymentId = paymentId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.paymentStatus = "Pending";
    }

    public void run() {
        synchronized (this) { 
            try {
                if (processPayment()) {
                    System.out.println("Payment Successful!");
                }
            } catch (InvalidPaymentException e) {
                System.out.println("Payment Error: " + e.getMessage());
            }
        }
    }

    public boolean processPayment() throws InvalidPaymentException {
        if (amount <= 0) {
            throw new InvalidPaymentException("Payment amount must be positive.");
        }
        paymentStatus = "Completed";
        return true;
    }

    public String generateReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("Payment ID: ").append(paymentId)
          .append("\nMethod: ").append(paymentMethod)
          .append("\nAmount: ").append(amount)
          .append("\nStatus: ").append(paymentStatus);
        return sb.toString();
    }
}
