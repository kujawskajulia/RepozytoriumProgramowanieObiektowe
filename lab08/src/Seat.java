public class Seat {
    private final int number;
    private boolean reserved;
    public Seat(int number) {
        this.number = number;
        this.reserved = false;
    }
    public int getNumber() {
        return number;
    }
    public boolean isReserved() {
        return reserved;
    }
    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }
}