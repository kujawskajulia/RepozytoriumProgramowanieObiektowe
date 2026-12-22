import java.util.*;

public class Main {
    static void main(){
        //zadanie1();
        //zadanie2();
        //zadanie3();
        //zadanie4();
        //zadanie5();
        //zadanie6();
        //zadanie7();
        //zadanie10();
        //zadanie11();
        //zadanie12();
        //zadanie13();
        //zadanie14();
        //zadanie15();
        //zadanie16();
        zadanie18();
    }
    static void zadanie1(){
        Box<Integer> intBox =
                new Box<>(10);

        Box<Double> doubleBox =
                new Box<>(3.14);

        Box<String> stringBox =
                new Box<>("Ola");
        System.out.println(intBox.getValue());
        System.out.println(doubleBox.getValue());
        System.out.println(stringBox.getValue());
    }
    static void zadanie2(){
        Pair<String, Integer> age =
                new Pair<>(
                        "Anna",
                        21
                );
        Pair<Integer, String> name =
                new Pair<>(
                        21,
                        "Anna"
                );
        System.out.println(name.getKey() + name.getValue());
        System.out.println(age.getKey() + age.getValue());
    }
    public static <T> T first(List<T> values) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("Lista nie może być pusta ani null.");
        }
        return values.get(0);
    }
    static void zadanie3(){
        List<String> words = List.of("Ania", "Ola", "Hania");
        System.out.println(first(words));
        List<Integer> numbers = List.of(10, 20, 30);
        System.out.println(first(numbers));
        List<Double> doubles = List.of(19.99, 2.20, 100.0);
        System.out.println(first(doubles));
    }
    static void zadanie4(){
        NumberBox<Integer> intBox = new NumberBox<>(2);
        System.out.println("Double: " + intBox.doubleValue() + ", square: " + intBox.square());
        NumberBox<Double> doubleBox = new NumberBox<>(2.2);
        System.out.println("Double: " + doubleBox.doubleValue() + ", square: " + doubleBox.square());
        NumberBox<Long> longBox = new NumberBox<>(200L);
        System.out.println("Double: " + longBox.doubleValue() + ", square: " + longBox.square());
        //NumberBox<String> stringBox = new NumberBox<>("Tekst");
    }
    public static <
            T extends Comparable<T>
            > T max(
            T first,
            T second
    ) {
        if (
                first.compareTo(second) >= 0
        ) {
            return first;
        }

        return second;
    }
    static void zadanie5(){
        System.out.println("Integer: " + max(2, 22));
        System.out.println("String: " + max("Kot", "Kotek"));
    }
    public static double sum(
            List<? extends Number> values
    ) {
        double result = 0;
        for (Number value : values) {
            result += value.doubleValue();
        }
        //values.add(10);  Kompilator odrzuca metodę, poniewaz nie zna dokładnego typu listy przekazanej w trakcie działania programu
        return result;
    }
    static void zadanie6(){
        double intSum = sum(List.of(1, 2, 3));
        System.out.println("Suma Integer: " + intSum);
        double doubleSum = sum(List.of(1.5, 2.5, 3.5));
        System.out.println("Suma Double: " + doubleSum);
    }
    public static void addDefaults(List<? super Integer> values) {
        values.add(10);
        values.add(20);
        values.add(30);
        Object firstElement = values.get(0);
        //Integer intElement = values.get(0);
        //Number numElement = values.get(0);
    }
    static void zadanie7(){
        List<Integer> integers = new ArrayList<>();
        addDefaults(integers);
        System.out.println("List<Integer>: " + integers);
        List<Number> numbers = new ArrayList<>();
        addDefaults(numbers);
        System.out.println("List<Number>: " + numbers);
        List<Object> objects = new ArrayList<>();
        addDefaults(objects);
        System.out.println("List<Object>: " + objects);
    }
    public static <T> List<T> merge(
            List<? extends T> first,
            List<? extends T> second
    ) {
        List<T> result = new ArrayList<>(first.size() + second.size());
        result.addAll(first);
        result.addAll(second);
        return result;
    }
    static void zadanie10(){
        List<String> names = new ArrayList<>();
        names.add("Ania");
        names.add("Kasia");
        names.add("Ola");
        names.add("Wiola");
        System.out.println("Po dodaniu: " + names);
        String drugie = names.get(1);
        System.out.println("Element pod indeksem 1: " + drugie);
        names.set(2, "Aleksandra");
        System.out.println("Po zmianie indeksu 2: " + names);
        names.remove("Wiola");
        System.out.println("Po usunięciu 'Wiola': " + names);
        boolean hasAnia = names.contains("Ania");
        System.out.println("Czy lista zawiera 'Ania'?: " + hasAnia);
        System.out.println("Wszystkie imiona:");
        for (String name : names) {
            System.out.println(name);
        }
    }
    public static <T> Set<T> unique(List<T> values) {
        if (values == null) {
            return new LinkedHashSet<>();
        }
        return new LinkedHashSet<>(values);
    }
    static void zadanie11(){
        List<String> letters = List.of("A", "B", "A", "C", "B");
        Set<String> unique = unique(letters);
        System.out.println("Wejście: " + letters);
        System.out.println("Wyjście: " + unique);
    }
    public static Map<String, Integer> countWords(List<String> words) {
        Map<String, Integer> wordCounts = new LinkedHashMap<>();
        if (words == null) {
            return wordCounts;
        }
        for (String word : words) {
            if (wordCounts.containsKey(word)) {
                wordCounts.put(word, wordCounts.get(word) + 1);
            } else {
                wordCounts.put(word, 1);
            }
        }
        return wordCounts;
    }
    static void zadanie12(){
        List<String> words = List.of("java", "oop", "java", "class", "oop", "java");
        Map<String, Integer> result = countWords(words);
        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
    static void zadanie13(){
        Map<String, Double> products = Map.of(
                "Jabłko", 2.2,
                "Truskawka", 5.0,
                "Malina", 7.29,
                "Wisnia", 1.1
        );
        for (Map.Entry<String, Double> entry : products.entrySet()) {
            System.out.println(entry.getKey() + ", " + entry.getValue() + " zł");
        }
        Map.Entry<String, Double> mostExpensive = null;
        for (Map.Entry<String, Double> entry : products.entrySet()) {
            if (mostExpensive == null || entry.getValue() > mostExpensive.getValue()) {
                mostExpensive = entry;
            }
        }
        System.out.println("\nNajdroższy produkt:");
        if (mostExpensive != null) {
            System.out.println(mostExpensive.getKey() + ", " + mostExpensive.getValue() + " zł");
        } else {
            System.out.println("Mapa produktów jest pusta");
        }
    }
    static void zadanie14(){
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("Ania");
        queue.offer("Ola");
        queue.offer("Kasia");
        queue.offer("Zosia");
        queue.offer("Ewa");
        System.out.println("Stan początkowy kolejki: " + queue);
        System.out.println("Pierwszy w kolejce: " + queue.peek());
        while (!queue.isEmpty()) {
            String servedCustomer = queue.poll();
            System.out.println("Obsłużono: " + servedCustomer + " Dalej w kolejce: " + queue.size());
        }
        System.out.println(queue.poll());
    }
    static void zadanie15(){
        Deque<String> cookingSteps = new ArrayDeque<>();
        cookingSteps.push("Nastaw wodę na makaron");
        cookingSteps.push("Posiekaj cebulę");
        cookingSteps.push("Wrzuć pomidory na patelnię");
        cookingSteps.push("Wsyp 2 łyzeczki soli");
        System.out.println("Historia gotowania (od ostatniego kroku): " + cookingSteps);
        System.out.println("Ostatni wykonany krok (peek): " + cookingSteps.peek());
        System.out.println("\nCofamy kroki (UNDO):");
        while (!cookingSteps.isEmpty()) {
            String undoneStep = cookingSteps.pop();
            System.out.println("Cofnięto: " + undoneStep);
        }
        try {
            cookingSteps.pop();
        } catch (NoSuchElementException e) {
            System.out.println("Błąd! Stos jest pusty" + e.getClass().getSimpleName());
        }
        System.out.println("Bezpieczne cofnięcie: " + cookingSteps.poll());
    }
    static void zadanie16(){
        List<Integer> values = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));
        //try {
        //    for (Integer value : values) {
        //        if (value % 2 == 0) {
        //            values.remove(value);
        //        }
        //    }
        Iterator<Integer> iterator = values.iterator();
        while (iterator.hasNext()) {
            Integer value = iterator.next();
            if (value % 2 == 0) {
                iterator.remove();
            }
        }
        System.out.println("Wynik po usunięciu parzystych: " + values);
    }
    static void zadanie18(){
        Set<Student> students = new HashSet<>();
        students.add(new Student("12345", "Jan Kowalski"));
        students.add(new Student("12345", "Jan Kowalski"));
    }
    static void zadanie19(){
        List<String> original = new ArrayList<>(List.of("A", "B"));
        List<String> view = Collections.unmodifiableList(original);
        try {
            view.add("C");
        } catch (UnsupportedOperationException e) {
            System.out.println("1.BŁĄD -> " + e.getClass().getSimpleName());
        }
        original.add("C");
        System.out.println("3. Widok po zmianie oryginału" + view);
        List<String> immutableList = List.of("A", "B");
        try {
            immutableList.add("C");
        } catch (UnsupportedOperationException e) {
            System.out.println("BŁĄD -> " + e.getClass().getSimpleName());
        }
    }
}
