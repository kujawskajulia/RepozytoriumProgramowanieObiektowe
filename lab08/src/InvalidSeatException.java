public class InvalidSeatException extends RuntimeException {
    public InvalidSeatException(String message) {
        super(message);
    }
}
//Unchecked: podanie nieistniejącego numeru miejsca to błąd programistyczny. Taka sytuacja nie powinna w ogóle trafić do logiki serwisu, dlatego kompilator nie musi wymuszać jego ciągłego łapania w bloku try-catch.