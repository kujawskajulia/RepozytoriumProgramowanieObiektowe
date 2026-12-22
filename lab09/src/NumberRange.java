import java.util.Iterator;
import java.util.NoSuchElementException;

public class NumberRange implements Iterable<Integer> {
    private final int from;
    private final int to;
    public NumberRange(int from, int to) {
        this.from = from;
        this.to = to;
    }
    @Override
    public Iterator<Integer> iterator() {
        return new RangeIterator();
    }
    private class RangeIterator implements Iterator<Integer> {
        private int current = from;
        @Override
        public boolean hasNext() {
            return current <= to;
        }
        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Koniec zakresu: brak kolejnych elementów.");
            }
            return current++;
        }
    }
}