import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static final String FILE = "reservations.csv";

    // Reservation objects -> lines in the file
    public static void save(List<Reservation> reservations) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Reservation r : reservations) {
            String method = (r.getPaymentMethod() == null) ? "NONE" : r.getPaymentMethod().name();
            lines.add(r.getId() + "," + r.getGuest().getName() + "," + r.getGuest().getPhone() + ","
                    + r.getRoom().getRoomNumber() + "," + r.getCheckIn() + "," + r.getCheckOut() + ","
                    + r.getStatus() + "," + method);
        }
        Files.write(Paths.get(FILE), lines);
    }

    // Lines in the file -> Reservation objects
    public static List<Reservation> load(List<room> rooms) throws IOException {
        List<Reservation> result = new ArrayList<>();
        Path path = Paths.get(FILE);
        if (!Files.exists(path)) {
            return result;   // first run: no file yet
        }
        for (String line : Files.readAllLines(path)) {
            String[] p = line.split(",");
            int id = Integer.parseInt(p[0]);
            Guest guest = new Guest(p[1], p[2]);
            int roomNo = Integer.parseInt(p[3]);
            LocalDate in = LocalDate.parse(p[4]);
            LocalDate out = LocalDate.parse(p[5]);

            room room = null;
            for (room r : rooms) {
                if (r.getRoomNumber() == roomNo) {
                    room = r;
                }
            }

            Reservation res = new Reservation(id, guest, room, in, out);
            res.setStatus(ReservationStatus.valueOf(p[6]));
            if (!p[7].equals("NONE")) {
                res.setPaymentMethod(PaymentMethod.valueOf(p[7]));
            }
            result.add(res);
        }
        return result;
    }
}
