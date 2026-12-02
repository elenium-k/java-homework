package lesson3;

/**
 * Класс "Сотрудник" с полями: ФИО, должность, email, телефон, зарплата, возраст.
 */
public class Employee {
    private String fullName;   // ФИО
    private String position;   // должность
    private String email;      // email
    private String phone;      // телефон
    private int salary;        // зарплата
    private int age;           // возраст

    // Конструктор заполняет все поля при создании объекта
    public Employee(String fullName, String position, String email, String phone, int salary, int age) {
        this.fullName = fullName;
        this.position = position;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.age = age;
    }

    // Метод выводит информацию об объекте в консоль
    public void printInfo() {
        System.out.println("ФИО: " + fullName
                + ", должность: " + position
                + ", email: " + email
                + ", телефон: " + phone
                + ", зарплата: " + salary
                + ", возраст: " + age);
    }

    public int getAge() {
        return age;
    }
}
