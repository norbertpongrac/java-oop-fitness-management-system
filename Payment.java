import java.util.Date;

public class Payment {
    private int paymentId;
    private double amount;
    private Date paymentDate;
    private String paymentMethod;
    private String paymentStatus;

    public Payment(int paymentId, double amount, Date paymentDate,
                   String paymentMethod, String paymentStatus) {

        this.paymentId = paymentId;
        this.setAmount(amount);
        this.paymentDate = paymentDate;
        this.setPaymentMethod(paymentMethod);
        this.paymentStatus = paymentStatus;
    }

    public int getPaymentId() { return this.paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public double getAmount() { return this.amount; }

    public void setAmount(double amount) {
        if (amount >= 0) {
            this.amount = amount;
        } else {
            System.out.println("Payment amount cannot be negative.");
        }
    }

    public Date getPaymentDate() { return this.paymentDate; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }

    public String getPaymentMethod() { return this.paymentMethod; }
    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod != null && !paymentMethod.trim().isEmpty()) {
            this.paymentMethod = paymentMethod;
        } else {
            System.out.println("Invalid payment method.");
        }
    }

    public String getPaymentStatus() { return this.paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public boolean processPayment() {
        if (this.amount > 0) {
            this.paymentStatus = "Paid";
            return true;
        } else {
            this.paymentStatus = "Failed";
            return false;
        }
    }

    public String generateReceipt() {
        return "Payment Receipt:\n" +
               "ID: " + this.getPaymentId() + "\n" +
               "Amount: GBP " + String.format("%.2f", this.getAmount()) + "\n" +
               "Method: " + this.getPaymentMethod() + "\n" +
               "Status: " + this.getPaymentStatus();
    }
}