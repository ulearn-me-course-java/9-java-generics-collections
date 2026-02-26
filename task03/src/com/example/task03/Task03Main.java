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
        if (!charset.isRegistered()) {
            throw new IllegalArgumentException();
        }

        Map<String, Set<String>> map = new HashMap<>();
        Set<String> uniqueWords = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, charset))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim().toLowerCase();

                if (isValidLine(line)) {
                    uniqueWords.add(line);
                }
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }

        for (String word : uniqueWords) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            map.computeIfAbsent(key, k -> new TreeSet<>()).add(word);
        }

        List<Set<String>> result = new ArrayList<>();

        for (Set<String> group : map.values()) {
            if (group.size() >= 2) {
                result.add(group);
            }
        }

        result.sort(Comparator.comparing(set -> set.iterator().next()));

        return result;
    }

    private static boolean isValidLine(String line) {
        if (line.length() < 3) {
            return false;
        }

        for (char ch : line.toCharArray()) {
            if (!((ch >= 'а' && ch <= 'я') || ch == 'ё')) {
                return false;
            }
        }

        return true;
    }
}
