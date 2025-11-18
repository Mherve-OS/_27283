package _27283.q2;

import java.time.LocalDateTime;

public class Payment extends Entity {
    private LocalDateTime paymentDate;
    private String paymentMethod;
    private double amountPaid;

    public Payment(String paymentMethod, double amountPaid) {
        super();
        this.paymentDate = LocalDateTime.now();
        setPaymentMethod(paymentMethod);
        setAmountPaid(amountPaid);
    }

    // Getters and setters with validation
    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            System.out.println("Error: Payment method cannot be empty");
            return;
        }
        this.paymentMethod = paymentMethod.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        if (amountPaid <= 0) {
            System.out.println("Error: Amount paid must be greater than 0");
            return;
        }
        this.amountPaid = amountPaid;
        setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return "Payment #" + getId() + " - " + paymentMethod + ": $" + amountPaid + " on " + formatDate(paymentDate);
    }
}