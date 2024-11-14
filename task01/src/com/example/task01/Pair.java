package com.example.task01;

import java.util.function.BiConsumer;

public class Pair<T, U> {
    private final T first;
    private final U second;

    private Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }

    public boolean equals(Pair<T, U> value) {
        return this.first.equals(value.first) && this.second.equals(value.second);
    }

    public int hashCode() {
        return first.hashCode() + second.hashCode();
    }

    public static <T, U> Pair<T, U> of(T first, U second) {
        return new Pair<>(first, second);
    }

    public void ifPresent(BiConsumer<? super T, ? super U> action) {
        if(first != null && second != null)
            action.accept(first, second);
    }
}
