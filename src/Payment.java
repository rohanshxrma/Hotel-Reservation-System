public class Payment {
    private int reservationId;
    private double amount;
    private PaymentMethod method;
    private boolean paid;

    public Payment(int reservationId, double amount, PaymentMethod method) {
        this.reservationId = reservationId;
        this.amount = amount;
        this.method = method;
        this.paid = false;
    }
    

    public void process() {
        System.out.println("Processing Rs." + amount + " via " + method + "...");
        this.paid = true;
        System.out.println("Payment successful!");
    }

    public boolean isPaid() {
        return paid;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public int getReservationId() {
        return reservationId;
    }

    @Override
    public String toString() {
        return "Payment for booking #" + reservationId + " | Rs." + amount
                + " | " + method + " | " + (paid ? "PAID" : "PENDING");
    }
}