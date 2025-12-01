package com.example.task03;

import java.io.*;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.*;

public class Task03Main {

    public static void main(String[] args) throws IOException {

        List<Set<String>> anagrams = findAnagrams(new FileInputStream("task03/resources/singular.txt"), Charset.forName("windows-1251"));
        for (Set<String> anagram : anagrams) {
            System.out.println(anagram);
        }

    }

    public static List<Set<String>> findAnagrams(InputStream inputStream, Charset charset) {
        Map<String, Set<String>> anagramMap = new HashMap<>();

        readAndProcessWords(inputStream, charset, anagramMap);

        return createSortedResult(anagramMap);
    }

    private static void readAndProcessWords(InputStream inputStream, Charset charset,
                                            Map<String, Set<String>> anagramMap) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, charset))) {
            reader.lines()
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(word -> word.length() >= 3)
                    .filter(Task03Main::isValidRussianWord)
                    .forEach(word -> {
                        String key = getSortedLetters(word);
                        anagramMap.computeIfAbsent(key, k -> new TreeSet<>()).add(word);
                    });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static List<Set<String>> createSortedResult(Map<String, Set<String>> anagramMap) {
        return anagramMap.values().stream()
                .filter(group -> group.size() >= 2)
                .sorted(Comparator.comparing(group -> group.iterator().next()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    private static boolean isValidRussianWord(String word) {
        return word.chars().allMatch(Task03Main::isRussianLetter);
    }

    private static boolean isRussianLetter(int codePoint) {
        char c = (char) codePoint;
        return (c >= 'а' && c <= 'я') || c == 'ё';
    }

    private static String getSortedLetters(String word) {
        char[] letters = word.toCharArray();
        Arrays.sort(letters);
        return new String(letters);
    }
}
