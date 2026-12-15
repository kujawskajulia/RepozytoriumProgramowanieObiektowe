public class BankAccount{
    private double balance;
    public BankAccount(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return this.balance;
    }
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Kwota musi być większa od 0.");
        }
        if (amount > this.balance) {
            throw new InsufficientFundsException("Brak środków.");
        }
        this.balance -= amount;
    }
}
//IllegalArgumentException informuje o nieprawidłowym uzyciu metody, natomiast InsufficientFundsException informuje o niespełnieniu warunku mimo poprawnych danych wejściowych.