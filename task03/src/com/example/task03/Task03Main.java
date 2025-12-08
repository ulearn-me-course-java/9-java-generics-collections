package com.example.task03;

import java.io.*;
import java.nio.charset.Charset;
import java.util.*;

public class Task03Main {

    public static void main(String[] args) throws IOException {
        List<Set<String>> anagrams = findAnagrams(new FileInputStream("task03/resources/singular.txt"), Charset.forName("windows-1251"));
        for (Set<String> anagram : anagrams) {
            System.out.println(anagram);
        }
    }

    public static List<Set<String>> findAnagrams(InputStream inputStream, Charset charset) {
        // Читаем все слова из потока
        List<String> words = readWords(inputStream, charset);

        // Создаем мапу для группировки анаграмм
        Map<String, TreeSet<String>> anagramGroups = new HashMap<>();

        // Обрабатываем каждое слово
        for (String word : words) {
            // Приводим к нижнему регистру
            String lowerWord = word.toLowerCase();

            // Проверяем условия фильтрации
            if (!isValidWord(lowerWord)) {
                continue;
            }

            // Создаем ключ-сигнатуру (отсортированные буквы)
            String signature = getSignature(lowerWord);

            // Добавляем слово в соответствующую группу
            anagramGroups
                    .computeIfAbsent(signature, k -> new TreeSet<>())
                    .add(lowerWord);
        }

        // Фильтруем и сортируем результаты
        return prepareResult(anagramGroups);
    }

    private static List<String> readWords(InputStream inputStream, Charset charset) {
        List<String> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, charset))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String word = line.trim();
                if (!word.isEmpty()) {
                    words.add(word);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading input stream", e);
        }

        return words;
    }

    private static boolean isValidWord(String word) {
        // Проверяем длину слова
        if (word.length() < 3) {
            return false;
        }

        // Проверяем, что слово состоит только из русских букв
        if (!word.matches("[а-яё]+")) {
            return false;
        }

        return true;
    }

    private static String getSignature(String word) {
        // Преобразуем слово в массив символов и сортируем
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    private static List<Set<String>> prepareResult(Map<String, TreeSet<String>> anagramGroups) {
        List<Set<String>> result = new ArrayList<>();

        // Отбираем только группы с 2+ словами
        for (TreeSet<String> group : anagramGroups.values()) {
            if (group.size() >= 2) {
                result.add(group);
            }
        }

        // Сортируем группы по первому слову
        result.sort((group1, group2) -> {
            String first1 = group1.iterator().next();
            String first2 = group2.iterator().next();
            return first1.compareTo(first2);
        });

        return result;
    }
}