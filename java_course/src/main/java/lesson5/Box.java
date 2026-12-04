package lesson5;

import java.util.ArrayList;

/**
 * Коробка с фруктами одного типа.
 * Дженерик T extends Fruit гарантирует: в коробку нельзя положить
 * "что попало", а пересьпать фрукты можно только в коробку того же типа.
 */


public class Box<T extends Fruit> {

    private final ArrayList<T> fruits = new ArrayList<>();

    /** Добавить один фрукт в коробку. */
    public void addFruit(T fruit) {
        fruits.add(fruit);
    }

    /** Добавить сразу несколько фруктов. */
    @SafeVarargs
    public final void addFruits(T... newFruits) {
        for (T fruit : newFruits) {
            fruits.add(fruit);
        }
    }

    /**
     * Вес коробки: вес одного фрукта умножить на количество.
     * Коробка одного типа — вес фрукта беру у первого элемента.
     */
    public float getWeight() {
        if (fruits.isEmpty()) {
            return 0.0f;
        }
        return fruits.size() * fruits.get(0).getWeight();
    }

    public int getCount() {
        return fruits.size();
    }

    /**
     * Сравнение с другой коробкой: true — если массы равны.
     * Сравнивать можно коробки с яблоками и апельсинами,
     * поэтому параметр — Box<? extends Fruit>, а не только тот же тип.
     */
    public boolean compare(Box<? extends Fruit> other) {
        return Math.abs(this.getWeight() - other.getWeight()) < 1e-4f;
    }

    /**
     * Пересыпать фрукты из текущей коробки в другую.
     * Box<T> гарантирует: яблоки нельзя высыпать в коробку с апельсинами.
     * После пересыпания текущая коробка пуста.
     */
    public void transferTo(Box<T> other) {
        other.fruits.addAll(this.fruits);
        this.fruits.clear();
    }
}
