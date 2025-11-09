package com.example.task01;

import java.util.Objects;
import java.util.function.BiConsumer;

public class Pair<K, V> {
   K first;
   V second;

   K getFirst(){
       return first;
   }
   V getSecond(){
       return second;
   }

    private Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    public static <K, V> Pair<K,V> of(K first, V second){
        return new Pair<>(first, second);
    }

    public void ifPresent(BiConsumer<? super K,? super V> action) {
        if (first != null && second != null)
            action.accept(first, second);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Pair<?, ?> pair = (Pair<?, ?>) o;

        return Objects.equals(first, pair.first) &&
                Objects.equals(second, pair.second);
    }

    public int hashCode() {
        return Objects.hash(first, second);
    }
}
