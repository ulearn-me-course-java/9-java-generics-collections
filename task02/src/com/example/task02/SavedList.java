package com.example.task02;

import java.io.*;
import java.util.ArrayList;
import java.util.AbstractList;

public class SavedList<E extends Serializable> extends AbstractList<E> {
    private final File file;
    private final ArrayList<E> list;

    public SavedList(File file) {
        this.file = file;
        this.list = loadFromFile();
    }

    @SuppressWarnings("unchecked")
    private ArrayList<E> loadFromFile() {
        // Если файл не существует, возвращаем пустой список
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            // Читаем объект из файла и приводим к нужному типу
            Object obj = ois.readObject();
            return (ArrayList<E>) obj;
        } catch (IOException | ClassNotFoundException e) {
            // Если произошла ошибка чтения, возвращаем пустой список
            return new ArrayList<>();
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            // Сохраняем текущее состояние списка в файл
            oos.writeObject(list);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save list to file", e);
        }
    }

    @Override
    public E get(int index) {
        return list.get(index);
    }

    @Override
    public E set(int index, E element) {
        E previous = list.set(index, element);
        saveToFile(); // Сохраняем после изменения
        return previous;
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public void add(int index, E element) {
        list.add(index, element);
        saveToFile(); // Сохраняем после добавления
    }

    @Override
    public E remove(int index) {
        E removed = list.remove(index);
        saveToFile(); // Сохраняем после удаления
        return removed;
    }

    // Переопределяем дополнительные методы для обеспечения сохранения
    @Override
    public boolean add(E element) {
        boolean result = list.add(element);
        if (result) {
            saveToFile();
        }
        return result;
    }

    @Override
    public void clear() {
        list.clear();
        saveToFile();
    }

    @Override
    public boolean remove(Object o) {
        boolean result = list.remove(o);
        if (result) {
            saveToFile();
        }
        return result;
    }
}