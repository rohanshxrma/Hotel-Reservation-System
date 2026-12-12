import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Reservation {
    private int id;
    private Guest guest;
    private room room;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private ReservationStatus status;

    public Reservation(int id, Guest guest, room room, LocalDate checkIn, LocalDate checkOut) {
        if (!checkOut.isAfter(checkIn)) {
    throw new IllegalArgumentException("Check-out must be after check-in");
}
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.status = ReservationStatus.CONFIRMED;
    }

    public int getId() { return id; }
    public Guest getGuest() { return guest; }
    public room getRoom() { return room; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public ReservationStatus getStatus() { return status; }

    public int getNights() {
    return (int) ChronoUnit.DAYS.between(checkIn, checkOut);
}
public void cancel() {
    this.status = ReservationStatus.CANCELLED;
}

public double getTotalAmount() {
    return getNights() * room.getPrice();
}
private PaymentMethod paymentMethod;   // null means not paid yet

public PaymentMethod getPaymentMethod() { return paymentMethod; }
public void setPaymentMethod(PaymentMethod m) { this.paymentMethod = m; }
public void setStatus(ReservationStatus s) { this.status = s; }

    @Override
    public String toString() {
        return "Reservation #" + id + " | " + guest + " | " + room + " | "
                + checkIn + " to " + checkOut + " | " + status;
    }
}