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
        Map<String, Set<String>> anagramMap = new TreeMap<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, charset))){
            List<String> strings = reader.lines()
                    .map(String::toLowerCase)
                    .filter(x -> x.chars().allMatch(c -> c >= 'а' && c <= 'я') && x.length() >= 3)
                    .collect(Collectors.toList());
            for (String string : strings) {
                char[] stringChars = string.toCharArray();
                Arrays.sort(stringChars);
                String key = new String(stringChars);
                anagramMap.computeIfAbsent(key, set -> new TreeSet<>()).add(string);
            }
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода");
        }

        return anagramMap.values()
                .stream()
                .filter(set -> set.size() >= 2)
                .collect(Collectors.toList());
    }
}
