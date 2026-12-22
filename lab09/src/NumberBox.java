public class NumberBox<T extends Number> {
    private T value;
    public NumberBox(T value) {
        this.value = value;
    }
    public double doubleValue() {
        return value.doubleValue();
    }
    public double square() {
        double val = value.doubleValue();
        return val * val;
    }
}