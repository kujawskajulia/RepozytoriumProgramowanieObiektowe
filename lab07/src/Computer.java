public class Computer {
    private String model;
    public Computer(String model){
        this.model = model;
    }
    public static class Specifications{
        int ramGb;
        int diskGb;
        String processor;
        public Specifications(int ramGb, int diskGb, String processor){
            this.ramGb = ramGb;
            this.diskGb = diskGb;
            this.processor = processor;
        }
        public void print(){
            System.out.println("Ram Gb: " + this.ramGb + "\nDisk Gb: " + this.diskGb + "\nProcesor: " + this.processor);
            //System.out.println(Computer.this.model);
            //System.out.println(model); Statyczna klasa zagnieżdżona należy logicznie do klasy zewnętrznej, ale nie jest powiązana z konkretną instancją klasy zewnętrznej, nie może bezpośrednio odczytać niestatycznego pola bez posiadania referencji do konkretnego Computer.
        }
    }
}
