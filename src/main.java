import java.time.LocalDate;
import java.util.List;

public class main {
    public static void main(String[] args) throws Exception {
        HotelService hotel = new HotelService();
        LocalDate in = LocalDate.of(2026, 12, 20);
        LocalDate out = LocalDate.of(2026, 12, 23);

        List<room> free = hotel.searchAvailable(roomType.STANDARD, in, out);
        System.out.println("Free standard rooms: " + free.size());

        Reservation res = hotel.book(new Guest("Rohan", "9876543210"),
                free.get(0), in, out, PaymentMethod.UPI);
        System.out.println(res);

        free = hotel.searchAvailable(roomType.STANDARD, in, out);
        System.out.println("Free standard rooms now: " + free.size());

        System.out.println("Cancelled: " + hotel.cancel(res.getId()));

        free = hotel.searchAvailable(roomType.STANDARD, in, out);
        System.out.println("Free after cancel: " + free.size());
    }
}