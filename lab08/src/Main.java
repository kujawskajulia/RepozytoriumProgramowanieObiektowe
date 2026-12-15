import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main{
    static void main(){
        //zadanie1();
        //zadanie2();
        //zadanie3();
        //zadanie4();
        //zadanie6();
        //zadanie7();
        //zadanie8();
        //zadanie9();
        //zadanie10();
        //zadanie11();
        //zadanie12();
        //zadanie13();
        //zadanie14();
        //zadanie15();
    }
    static void zadanie1(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        String input = scanner.nextLine();
        try {
            int number = Integer.parseInt(input);
            System.out.println(number);
        } catch (NumberFormatException exception) {
            System.out.println("Niepoprawny format liczby.");
        }
    }
    public static int divide(
            int a,
            int b
    ){
        return a/b;
    }
    static void zadanie2(){
        //int pierwsza = divide(10, 0);
        try {
            int druga = divide(10, 0);
            System.out.println("Wynik: " + druga);
        } catch (ArithmeticException exception) {
            System.out.println("Błąd: Nie można dzielić przez zero");
        }
    }
    public static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Bład: Minimalny wiek to 18.");
        }
        System.out.println("Wiek zaakceptowany.");
    }
    static void zadanie3(){
        int[] test = {23, 16, 18, -3};
        for (int age : test) {
            try {
                checkAge(age);
            }catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
    public static void validateEmail(
            String email
    ) throws InvalidEmailException {

        if (email == null || !email.contains("@")) {
            throw new InvalidEmailException("Niepoprawny adres e-mail.");
        }
        String czesc = email.substring(email.indexOf("@") + 1);

        if (!czesc.contains(".")) {
            throw new InvalidEmailException("Brak kropki po znaku @");
        }
    }
    static void zadanie4(){
        String[] test = {
                "julia.kujawska@icloud.com",
                "juliakujawska@icloudcom"
        };
        for (String email : test) {
            try {
                validateEmail(email);
            } catch (InvalidEmailException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
    static void zadanie6(){
        try {
            int number = Integer.parseInt("abc");
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("1. Błąd formatu liczby");
        } catch (RuntimeException e) {
            System.out.println("2. Wyjątek czasu wykonania");
        } catch (Exception e) {
            System.out.println("3. Ogólny wyjątek");
        }
        //Bloki catchmuszą być ułozone w kolejności od najbardziej szczegółowego typu wyjątku do najbardziej ogólnego. Wynika to z hierarchii dziedziczenia wyjątków- NumberFormatException dziedziczy po RuntimeException, a RuntimeException dziedziczy po Exception.
    }
    public static int getNumber(String[] tablica, int index){
        return Integer.parseInt(tablica[index]);
    }
    static void zadanie7(){
        String[] dane = {"10", "abc"};
        try {
            int wynik = getNumber(dane, 5);
            System.out.println(wynik);
        } catch (
                NumberFormatException
                | IndexOutOfBoundsException exception
        ){
            System.out.println("Wystąpił błąd danych.");
        }
    }
    public static void methodA(){
        System.out.println("Start methodA");
        try {
            methodB();
        } catch (DataProcessingException exception) {
            System.out.println("Wyjątek złapany w methodA: " + exception.getMessage());
        }
        System.out.println("Koniec methodA");
    }
    public static void methodB(){
        System.out.println("Start methodB");
        methodC();
        System.out.println("Koniec methodB");
    }
    public static void methodC(){
        System.out.println("Start methodC");
        throw new DataProcessingException("Błąd przetwarzania danych w methodC");
    }
    static void zadanie8(){
        methodA();
    }
    static void zadanie9(){
        System.out.println("Bez wyjątku");
        try {
            System.out.println("try");
        } catch (Exception exception) {
            System.out.println("catch");
        } finally {
            System.out.println("finally");
        }

        System.out.println("\nZ wyjątkiem obsłużonym");
        try {
            System.out.println("try");
            throw new Exception();
        } catch (Exception exception) {
            System.out.println("catch");
        } finally {
            System.out.println("finally");
        }

        System.out.println("\nZ wyjątkiem ponownie rzuconym");
        try {
            try {
                System.out.println("try");
                throw new Exception();
            } catch (Exception exception) {
                System.out.println("catch");
                throw exception;
            } finally {
                System.out.println("finally");
            }
        } catch (Exception e) {
            System.out.println("wyjątek wyleciał na zewnątrz");
        }
        //1. Bez wyjątku: try -> finally
        //2. Z wyjątkiem obsłuzonym: try -> catch -> finally
        //3. Z wyjątkiem ponownie rzuconym: try -> catch -> finally -> wyjątek wyleciał na zewnątrz
    }
    public static void printFile1(String path) throws IOException{
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
    static void zadanie10(){
        try {
            printFile1("data.txt");
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
        try {
            printFile1("brak.txt");
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
    }
    public static void printFile2(String path) throws IOException{
        try (
                BufferedReader reader =
                        new BufferedReader(
                                new FileReader(path)
                        )
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
    static void zadanie11(){
        try {
            printFile2("data.txt");
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
        try {
            printFile2("brak.txt");
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
    }
    static void zadanie12(){
        try (DatabaseConnection connection = new DatabaseConnection()) {
            connection.query();
        }
    }
    public static void loadConfiguration(String path) throws ConfigurationException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            System.out.println("Wczytano konfigurację: " + reader.readLine());
        } catch (IOException exception) {
            throw new ConfigurationException("Nie udało się wczytać pliku konfiguracyjnego: " + path, exception);
        }
    }
    static void zadanie13(){
        try {
            loadConfiguration("cos.txt");
        } catch (ConfigurationException exception) {
            System.out.println(exception.getMessage());
            System.out.println(exception.getCause());
        }
    }
    public static int readNumber(String text) {
        return Integer.parseInt(text);
    }
    static void zadanie14(){
        try {
            int number = readNumber("abc");
            System.out.println("Liczba: " + number);
        } catch (NumberFormatException exception) {
            System.out.println("Błąd: podany tekst nie jest liczbą całkowitą");
        }
    }
    static void zadanie15(){
        //for (int value : values) {
        //    System.out.println(value);
        //}
    }
}
