package com.example.task01;

import java.util.Objects;
import java.util.function.BiConsumer;

public class Pair<T, U> {
    private final T first;
    private final U second;

    // Закрытый конструктор
    private Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    // Статический фабричный метод
    public static <T, U> Pair<T, U> of(T first, U second) {
        return new Pair<>(first, second);
    }

    // Геттеры
    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }

    // Метод ifPresent с типизированным BiConsumer
    public void ifPresent(BiConsumer<? super T, ? super U> consumer) {
        if (first != null && second != null) {
            consumer.accept(first, second);
        }
    }

    // Переопределение equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pair<?, ?> pair = (Pair<?, ?>) obj;
        return Objects.equals(first, pair.first) &&
                Objects.equals(second, pair.second);
    }

    // Переопределение hashCode
    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }
}