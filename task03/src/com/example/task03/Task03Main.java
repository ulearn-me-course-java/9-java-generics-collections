package com.example.task03;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Set;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Task03Main {

    public static void main(String[] args) throws IOException {

        List<Set<String>> anagrams = findAnagrams(new FileInputStream("task03/resources/singular.txt"), Charset.forName("windows-1251"));
        for (Set<String> anagram : anagrams) {
            System.out.println(anagram);
        }

    }

    public static List<Set<String>> findAnagrams(InputStream inputStream, Charset charset) {
        Map<String, TreeSet<String>> groups = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, charset))) {
            reader.lines()
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(word -> word.length() >= 3)
                    .filter(word -> word.matches("[а-яё]+"))
                    .forEach(word -> {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                        groups.computeIfAbsent(key, k -> new TreeSet<>()).add(word);
                    });
        } catch (IOException e) {
            return new ArrayList<>();
        }

        return groups.values().stream()
                .filter(group -> group.size() >= 2)
                .sorted(Comparator.comparing(TreeSet::first)) // сортируем по первому слову
                .collect(Collectors.toList());
    }

}
