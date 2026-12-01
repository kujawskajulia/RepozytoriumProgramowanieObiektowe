public class BankAccount {
    private String owner;
    private double balance;
    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
    public class Transaction {
        private String description;
        private double amount;

        public Transaction(String description, double amount) {
            this.description = description;
            this.amount = amount;
        }
        public void print(){
            System.out.println("właściciel: "+owner+"tranzakcja na: "+amount);
        }
    }
}
