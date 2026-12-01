public class Main {
    static void main(){
        //zad5();
        //zad6();
        zad9();
    }
    static void zad1(){
        Computer.Specifications specifications = new Computer.Specifications(32, 64, "nowy");
    }
    static void zad2(){
        BankAccount account1 = new BankAccount("Jan Kowalski", 1500);
        BankAccount account2 = new BankAccount("Anna Nowak", 3200);
        BankAccount.Transaction transaction1 =
                account1.new Transaction("zakupy", 250);
        BankAccount.Transaction transaction2 =
                account2.new Transaction("szkoła", 250);
    }
    static void zad5(){
        String[] names = {"Jula", "kot", "", null, "jo"};
        zad5.validateNames(names);
    }
    static void zad6(){
        int minimumLength = 5;
        //minimumLength = 10; Zmienna lokalna jest effectively final, gdy nie została oznaczona słowem kluczowym final, ale po zainicjalizowaniu jej wartość nigdy nie ulega zmianie.
        class Validator {

            public boolean isValid(
                    String value
            ) {
                return value != null
                        && value.length()
                        >= minimumLength;
            }
        }
    }
    static void zad7(){
        Validator emailValidator = new Validator() {
            @Override
            public boolean isValid(String value) {
                if (value == null || !value.contains("@")) {
                    return false;
                }
                String po = value.substring(value.indexOf('@'));
                return po.contains(".");
            }
        };
    }
    static void zad8(){
        Button button = new Button();
        button.setClickListener(new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("Przycisk został kliknięty!");
            }
        });
        button.click();
    }
    static void zad9(){
        Task task = new Task(){
            private int counter = 0;
            @Override
            public void execute() {
                this.counter++;
                System.out.println("Wykonanie nr: " + this.counter);
            }
        };
        task.execute();
        task.execute();
        task.execute();
        task.execute();
        task.execute();
    }
}
