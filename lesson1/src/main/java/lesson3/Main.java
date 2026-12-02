package lesson3;

public class Main {
    public static void main(String[] args) {
        // Вначале объявляем массив объектов
        Employee[] employeesArray = new Employee[5];

        // Потом для каждой ячейки массива задаем объект
        employeesArray[0] = new Employee("Иванов Иван Иванович", "Инженер", "ivivan@mailbox.com", "89231231212", 30000, 30);
        employeesArray[1] = new Employee("Петров Пётр Петрович", "Аналитик", "petrov@company.com", "89131234567", 45000, 45);
        employeesArray[2] = new Employee("Сидорова Анна Сергеевна", "Менеджер", "sidorova@company.com", "89051234321", 50000, 38);
        employeesArray[3] = new Employee("Козлова Мария Владимировна", "Бухгалтер", "kozlova@company.com", "89501239876", 55000, 52);
        employeesArray[4] = new Employee("Смирнов Алексей Дмитриевич", "Разработчик", "smirnov@company.com", "89601234500", 70000, 41);

        // С помощью цикла выводим информацию только о сотрудниках старше 40 лет
        System.out.println("Сотрудники старше 40 лет:");
        for (Employee e : employeesArray) {
            if (e.getAge() > 40) {
                e.printInfo();
            }
        }
    }
}
