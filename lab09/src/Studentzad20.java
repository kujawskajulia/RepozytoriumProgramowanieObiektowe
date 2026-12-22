public class Studentzad20 {
    private final Integer id;
    private final String name;
    public Studentzad20(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    @Override
    public String toString() {
        return id + " : " + name;
    }
}
