package lesson5;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        // 1. Смена двух элементов массива местами
        Integer[] numbers = {1, 2, 3, 4, 5};
        ArrayUtils.swap(numbers, 0, 4);
        System.out.println("Integer[] после swap: " + Arrays.toString(numbers));

        String[] words = {"яблоко", "апельсин", "банан"};
        ArrayUtils.swap(words, 0, 2);
        System.out.println("String[] после swap:  " + Arrays.toString(words));

        // 2. Коробки с фруктами
        Box<Apple> appleBox = new Box<>();
        appleBox.addFruits(new Apple(), new Apple(), new Apple());
        System.out.println("\nappleBox: " + appleBox.getCount() + " шт., вес = " + appleBox.getWeight());

        Box<Orange> orangeBox = new Box<>();
        orangeBox.addFruits(new Orange(), new Orange());
        System.out.println("orangeBox: " + orangeBox.getCount() + " шт., вес = " + orangeBox.getWeight());

        // Сравнение коробок: 3.0f против 3.0f
        System.out.println("appleBox.compare(orangeBox): " + appleBox.compare(orangeBox));

        Box<Apple> anotherAppleBox = new Box<>();
        anotherAppleBox.addFruits(new Apple(), new Apple());
        System.out.println("appleBox.compare(anotherAppleBox): " + appleBox.compare(anotherAppleBox));

        // Пересыпание: яблоки только в коробку для яблок
        appleBox.transferTo(anotherAppleBox);
        System.out.println("\nПосле пересыпания:");
        System.out.println("appleBox: " + appleBox.getCount() + " шт., вес = " + appleBox.getWeight());
        System.out.println("anotherAppleBox: " + anotherAppleBox.getCount() + " шт., вес = " + anotherAppleBox.getWeight());

        // Такое не скомпилируется — как и требует условие:
        // appleBox.transferTo(orangeBox);
    }
}
