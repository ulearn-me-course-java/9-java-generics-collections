package com.example.task02;

import java.io.File;
import java.io.Serializable;
import java.nio.file.Files;
import java.util.AbstractList;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SavedList<E extends Serializable> extends AbstractList<E> {

    private final File file;
    private final List<E> list = new ArrayList<>();

    public SavedList(File file) {
        this.file = file;
        if (file.exists()) {
            try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file.toPath()))) {
                @SuppressWarnings("unchecked")
                List<E> loaded = (List<E>) in.readObject();
                list.addAll(loaded);
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException("Error downloading data from a file", e);
            }
        }
    }

    @Override
    public E get(int index) {
        return list.get(index);
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public E set(int index, E element) {
        E old = list.set(index, element);
        save();
        return old;
    }

    @Override
    public void add(int index, E element) {
        list.add(index, element);
        save();
    }

    @Override
    public E remove(int index) {
        E old = list.remove(index);
        save();
        return old;
    }

    private void save() {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file.toPath()))) {
            out.writeObject(list);
        } catch (IOException e) {
            throw new RuntimeException("Error saving data to file", e);
        }
    }
}
