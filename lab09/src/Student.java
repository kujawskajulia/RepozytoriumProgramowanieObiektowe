import java.util.Objects;

public class Student {
    private final String albumNumber;
    private final String name;
    public Student(String albumNumber, String name) {
        this.albumNumber = albumNumber;
        this.name = name;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(albumNumber, student.albumNumber);
    }
    @Override
    public int hashCode() {
        return Objects.hash(albumNumber);
    }
    @Override
    public String toString() {
        return albumNumber + " : " + name;
    }
}