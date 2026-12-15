public class ReservationService {
    private final Seat[] seats;
    public ReservationService(int totalSeats) {
        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Liczba miejsc musi być większa od 0");
        }
        this.seats = new Seat[totalSeats];
        for (int i = 0; i < totalSeats; i++) {
            this.seats[i] = new Seat(i + 1);
        }
    }
    public void reserve(int seatNumber) throws SeatAlreadyReservedException {
        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new InvalidSeatException("Niepoprawny numer miejsca: " + seatNumber);
        }
        Seat seat = seats[seatNumber - 1];
        if (seat.isReserved()) {
            throw new SeatAlreadyReservedException("Miejsce nr " + seatNumber + " jest już zajęte");
        }
        seat.setReserved(true);
        System.out.println("Zarezerwowano miejsce nr " + seatNumber);
    }
}