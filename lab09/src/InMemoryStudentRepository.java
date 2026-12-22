import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryStudentRepository implements Repository<Integer, Studentzad20> {
    private final Map<Integer, Studentzad20> storage = new HashMap<>();
    @Override
    public void save(Studentzad20 value) {
        if (value == null || value.getId() == null) {
            throw new IllegalArgumentException("Student oraz jego ID nie mogą być null.");
        }
        storage.put(value.getId(), value);
    }
    @Override
    public Studentzad20 findById(Integer id) {
        return storage.get(id);
    }
    @Override
    public List<Studentzad20> findAll() {
        return new ArrayList<>(storage.values());
    }
}