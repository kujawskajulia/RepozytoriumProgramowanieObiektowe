public class zad5 {
    public static void validateNames(String[] names) {
        class NameValidator {
            public boolean isValid(String name) {
                return name != null && !name.isEmpty() && name.length() >= 3;
            }
        }
        NameValidator validator = new NameValidator();
        if (names == null) {
            System.out.println("Tablica imion jest null.");
            return;
        }
        for (String name : names) {
            if (validator.isValid(name)) {
                System.out.println("poprawne");
            } else {
                System.out.println("błedne");
            }
        }
    }
}
