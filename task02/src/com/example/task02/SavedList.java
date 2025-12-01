package com.example.task02;

import java.io.File;
import java.io.Serializable;
import java.util.AbstractList;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SavedList<T extends Serializable> extends AbstractList<T> {
    private final File file;
    private final List<T> list;

    public SavedList(File file) {
        this.file = file;
        this.list = new ArrayList<>();

        if (file.exists() && file.length() > 0) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                List<T> loadedList = (List<T>) ois.readObject();
                list.addAll(loadedList);
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Ошибка загрузки: " + e.getMessage());
            }
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(new ArrayList<>(list));
        } catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    @Override
    public T get(int index) {
        return list.get(index);
    }

    @Override
    public T set(int index, T element) {
        T oldElement = list.set(index, element);
        saveToFile();
        return oldElement;
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public void add(int index, T element) {
        list.add(index, element);
        saveToFile();
    }

    @Override
    public boolean add(T element) {
        boolean result = list.add(element);
        saveToFile();
        return result;
    }

    @Override
    public T remove(int index) {
        T removedElement = list.remove(index);
        saveToFile();
        return removedElement;
    }
}
