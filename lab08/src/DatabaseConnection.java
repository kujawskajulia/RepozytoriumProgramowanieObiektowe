public class DatabaseConnection implements AutoCloseable{
    public DatabaseConnection() {
        System.out.println("Połączenie otwarte.");
    }
    public void query() {
        System.out.println("Wykonuję zapytanie.");
    }
    @Override
    public void close() {
        System.out.println("Połączenie zamknięte.");
    }
}