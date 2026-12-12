import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelService {
    private List<room> rooms = new ArrayList<>();
    private List<Reservation> reservations;

    public HotelService() throws IOException {
        // hotel's rooms (add or change as you like)
        rooms.add(new room(101, roomType.STANDARD));
        rooms.add(new room(102, roomType.STANDARD));
        rooms.add(new room(201, roomType.DELUXE));
        rooms.add(new room(202, roomType.DELUXE));
        rooms.add(new room(301, roomType.SUITE));

        // load old bookings from the file
        reservations = FileStorage.load(rooms);
    }

    // Is this room free for these dates?
    private boolean isAvailable(room room, LocalDate in, LocalDate out) {
        for (Reservation r : reservations) {
            if (r.getRoom().getRoomNumber() == room.getRoomNumber()
                    && r.getStatus() == ReservationStatus.CONFIRMED
                    && r.getCheckIn().isBefore(out)
                    && r.getCheckOut().isAfter(in)) {
                return false;   // dates overlap with an existing booking
            }
        }
        return true;
    }

    // SEARCH: all free rooms of a type for given dates
    public List<room> searchAvailable(roomType type, LocalDate in, LocalDate out) {
        List<room> result = new ArrayList<>();
        for (room room : rooms) {
            if (room.getType() == type && isAvailable(room, in, out)) {
                result.add(room);
            }
        }
        return result;
    }

    // BOOK: returns the booking, or null if the room is not free
    public Reservation book(Guest guest, room room, LocalDate in, LocalDate out,
                            PaymentMethod method) throws IOException {
        if (!out.isAfter(in) || !isAvailable(room, in, out)) {
            return null;
        }
        int id = 1001 + reservations.size();
        Reservation res = new Reservation(id, guest, room, in, out);

        Payment payment = new Payment(id, res.getTotalAmount(), method);
        payment.process();
        res.setPaymentMethod(method);

        reservations.add(res);
        FileStorage.save(reservations);
        return res;
    }

    // FIND: booking by id, or null
    public Reservation findById(int id) {
        for (Reservation r : reservations) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    // CANCEL: returns true if cancelled
    public boolean cancel(int id) throws IOException {
        Reservation r = findById(id);
        if (r == null || r.getStatus() == ReservationStatus.CANCELLED) {
            return false;
        }
        r.cancel();
        FileStorage.save(reservations);
        return true;
    }

    public List<Reservation> getAllReservations() {
        return reservations;
    }
}