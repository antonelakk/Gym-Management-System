package gymmanagement;

import java.time.LocalDate;

public class Payment {

    private final int paymentId;
    private final int memberId;
    private final double amount;
    private final LocalDate paymentDate;
    private final String paymentMethod;
    private boolean paid;

    public Payment(int paymentId, int memberId, double amount,
                   LocalDate paymentDate, String paymentMethod) {

        if (paymentId <= 0 || memberId <= 0) {
            throw new IllegalArgumentException("Invalid payment or member ID!");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }

        if (paymentDate == null) {
            throw new IllegalArgumentException("Payment date is required.");
        }

        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment method is required.");
        }

        this.paymentId = paymentId;
        this.memberId = memberId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod.trim();
        this.paid = false;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public int getMemberId() {
        return memberId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public boolean isPaid() {
        return paid;
    }

    public void markAsPaid() {
        if (paid) {
            throw new IllegalStateException("Payment is already marked as paid.");
        }
        paid = true;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId +
               "\nMember ID: " + memberId +
               "\nAmount: " + amount + " EUR" +
               "\nPayment Date: " + paymentDate +
               "\nPayment Method: " + paymentMethod +
               "\nPaid: " + paid;
    }
}

}
