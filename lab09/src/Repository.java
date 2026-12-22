import java.util.List;

interface Repository<ID, T> {
    void save(T value);
    T findById(ID id);
    List<T> findAll();
}