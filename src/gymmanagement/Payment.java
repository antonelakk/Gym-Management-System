package gymmanagement;

public class Payment {

    private int paymentId;
    private double amount;
    private String paymentDate;
    private String paymentMethod;
    private boolean paid;

    public Payment(int paymentId, double amount,
                   String paymentDate, String paymentMethod) {

        if (paymentId <= 0 || amount < 0) {
            throw new IllegalArgumentException("Invalid payment data!");
        }

        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.paid = false;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public boolean isPaid() {
        return paid;
    }

    public void markAsPaid() {
        paid = true;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId +
               "\nAmount: " + amount + " EUR" +
               "\nPayment Date: " + paymentDate +
               "\nPayment Method: " + paymentMethod +
               "\nPaid: " + paid;
    }
}