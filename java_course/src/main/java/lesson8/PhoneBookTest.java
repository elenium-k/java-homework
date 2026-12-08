package lesson8;

public class PhoneBookTest {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "+7-900-111-22-33");
        phoneBook.add("Петров", "+7-900-444-55-66");
        phoneBook.add("Иванов", "+7-900-777-88-99");   // однофамилец
        phoneBook.add("Сидоров", "+7-901-222-33-44");
        phoneBook.add("Иванов", "+7-901-555-66-77");   // ещё один однофамилец

        System.out.println("Иванов:   " + phoneBook.get("Иванов"));
        System.out.println("Петров:   " + phoneBook.get("Петров"));
        System.out.println("Сидоров:  " + phoneBook.get("Сидоров"));
        System.out.println("Кузнецов: " + phoneBook.get("Кузнецов")); // нет в справочнике
    }
}