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

        Map<String, Set<String>> groups = new HashMap<>();
        List<Set<String>> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, charset))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.toLowerCase();

                if (line.matches("[а-яё]{4,}")) {

                    char[] arr = line.toCharArray();
                    Arrays.sort(arr);
                    String key = new String(arr);

                    if (!groups.containsKey(key)) {
                        groups.put(key, new TreeSet<>());
                    }

                    groups.get(key).add(line);
                }
            }
        } catch (IOException e) {
            e.getStackTrace();
        }

        for (Set<String> check : groups.values()) {
            if (check.size() >= 2) {
                words.add(check);
            }
        }

        words.sort((a, b) -> {
            String firstA = a.iterator().next();
            String firstB = b.iterator().next();
            return firstA.compareTo(firstB);
        });

        return words;
    }
}
