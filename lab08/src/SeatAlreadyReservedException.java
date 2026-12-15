public class SeatAlreadyReservedException extends Exception {
    public SeatAlreadyReservedException(String message) {
        super(message);
    }
}
//checked: Próba rezerwacji miejsca, które zostało przed chwilą zajęte przez innego klienta, jest całkowicie naturalnym i przewidywalnym scenariuszem w systemach rezerwacyjnych. Zastosowanie wyjątku kontrolowanego zmusza programistę wywołującego metodę reserve() do jawnego zaplanowania reakcji na ten problem.