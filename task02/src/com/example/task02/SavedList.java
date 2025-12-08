package com.example.task02;

import java.io.*;
import java.util.AbstractList;
import java.util.ArrayList;

public class SavedList<E extends Serializable> extends AbstractList<E> {
    private final AbstractList<E> list = new ArrayList<>();
    private final File file;

    public SavedList(File file) {
        this.file = file;
        readFromFile();
    }

    @Override
    public E get(int index) {
        return list.get(index);
    }

    @Override
    public E set(int index, E element) {
        E e = list.set(index, element);
        writeToFile();
        return e;
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public void add(int index, E element) {
        list.add(index, element);
        writeToFile();
    }

    @Override
    public E remove(int index) {
        E e = list.remove(index);
        writeToFile();
        return e;
    }

    public void readFromFile() {
        ArrayList<E> loadList;
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(file))) {
            loadList = (ArrayList<E>) inputStream.readObject();
            list.clear();
            list.addAll(loadList);
        } catch (IOException | ClassNotFoundException e) {
            e.getStackTrace();
        }
    }

    public void writeToFile() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(file))) {
            outputStream.writeObject(list);
        } catch (IOException e) {
            e.getStackTrace();
        }
    }
}
