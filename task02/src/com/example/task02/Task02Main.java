package com.example.task02;

import java.io.File;
import java.io.IOException;

public class Task02Main {

    public static void main(String[] args) throws IOException {
        File file = new File("savedlist_test.bin");

        SavedList<String> list = new SavedList<>(file);

        // Добавляем
        list.add("A");
        list.add("B");
        list.add(0, "Start");
        System.out.println(list);

        // Замена
        list.set(1, "X");
        System.out.println(list);

        // Удаление
        list.remove(0);
        System.out.println(list);

        // Проверка загрузки из файла
        SavedList<String> newList = new SavedList<>(file);
        System.out.println(newList);
    }

}
