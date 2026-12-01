public class Company {
    private String name;
    public Company(String name) {
        this.name = name;
    }
    public class Department {
        private String name;
        public Department(String name) {
            this.name = name;
        }
        public void printNames() {
            System.out.println("Nazwa wew: " + this.name);
            System.out.println("Nazwa zew: " + Company.this.name);
            //Wewnątrz klasy wewnętrznej this oznacza obiekt klasy wewnętrznej, jeżeli chcemy jawnie odwołać się do obiektu klasy zewnętrznej, używamy pierw nazwy klasy.
        }
    }
}