import java.util.Scanner;

public class Practicum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        String city = scanner.nextLine();
        String start = "Привет! Меня зовут ";
        StringBuilder hello = new StringBuilder(start);
        hello.append(name);
        hello.append(". Я из города ");
        hello.append(city + ".");
        String asString = hello.toString();
        System.out.println(asString);
    }
}
