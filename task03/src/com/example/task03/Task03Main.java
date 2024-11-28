package com.example.task03;

import java.nio.charset.Charset;
import java.util.*;
import java.io.*;

public class Task03Main {

    public static void main(String[] args) throws IOException {
    }

    public static List<Set<String>> findAnagrams(InputStream inputStream, Charset charset) {
        List<Set<String>> group = new ArrayList<>();
        Map<String, Set<String>> anagramMap = new HashMap<>();

        try (BufferedReader buffer = new BufferedReader(new InputStreamReader(inputStream, charset)))
        {
            String string;
            while ((string = buffer.readLine()) != null)
            {
                String word = string.toLowerCase();
                String sortedWord = sortCharacters(word);

                if(sortedWord.length() < 3 || !sortedWord.matches("[а-яё]+"))
                    continue;

                if (!anagramMap.containsKey(sortedWord))
                {
                    SortedSet<String> anagramGroup = new TreeSet<>();
                    anagramGroup.add(word);
                    group.add(anagramGroup);
                    anagramMap.put(sortedWord, anagramGroup);
                } else
                {
                    Set<String> anagramGroup = anagramMap.get(sortedWord);
                    anagramGroup.add(word);
                }
            }
        } catch (IOException e)
        {
            e.printStackTrace();
        }

        Filter(group);
        sortAnagrams(group);

        return group;
    }

    private static void Filter(List<Set<String>> collection)
    {
        Iterator<Set<String>> it = collection.listIterator();
        while(it.hasNext())
        {
            Set<String> set = it.next();
            if(set.size() <= 1)
                it.remove();
        }
    }

    private static void sortAnagrams(List<Set<String>> anagramGroups)
    {
        anagramGroups.sort(Comparator.comparing(set -> Task03Main.getFirstElement(set)));
    }

    private static String getFirstElement(Set<String> set)
    {
        return set.stream().findFirst().orElse("");
    }

    private static String sortCharacters(String word)
    {
        char[] charArray = word.toLowerCase().toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }
}
