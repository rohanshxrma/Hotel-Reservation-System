# Hotel Reservation System

A console-based hotel reservation system in Java. It lets users search for rooms, book them, pay, view booking details and cancel reservations. Bookings are saved to a CSV file, so data stays after the program closes.

## Features

- Room categories: Standard, Deluxe, Suite (each with its own price per night)
- Search available rooms by category and dates
- Make a reservation with automatic total cost calculation
- Cancel a reservation (the room becomes available again)
- Simulated payment (Card / UPI / Cash)
- View booking details
- Booking data stored in `reservations.csv` using File I/O

## Concepts Used

- OOP: classes, objects, encapsulation, composition (a Reservation has a Guest and a Room), enums
- File I/O: reading and writing a CSV file
- Collections: `ArrayList`
- Date handling with `LocalDate`

## Project Structure

| File | Purpose |
|---|---|
| `RoomType.java` | Enum for room categories and their prices |
| `Room.java` | A single hotel room |
| `Guest.java` | The person making the booking |
| `Reservation.java` | A booking: guest, room, dates, status |
| `ReservationStatus.java` | Enum: CONFIRMED or CANCELLED |
| `PaymentMethod.java` | Enum: CARD, UPI, CASH |
| `Payment.java` | Simulated payment |
| `FileStorage.java` | Saves and loads bookings from the CSV file |
| `HotelService.java` | Core logic: search, book, cancel |
| `Main.java` | Console menu |

## How to Run

1. Install JDK 11 or higher.
2. Clone the repo:

```
git clone https://github.com/YOUR-USERNAME/hotel-reservation-system.git
cd hotel-reservation-system
```

3. Compile and run:

```
javac *.java
java Main
```

`reservations.csv` is created automatically on the first booking.

## Data Format

Each booking is one line in `reservations.csv`:

```
id,guestName,phone,roomNumber,checkIn,checkOut,status,paymentMethod
```

## Author

Rohan, BTech CSE, Chitkara University
