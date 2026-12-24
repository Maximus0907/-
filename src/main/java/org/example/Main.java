package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку текста:");
        String line = scanner.nextLine();

        String cleaned = cleanText(line);
        String[] words = cleaned.split(" ");

        Set<String> uniqueWords = new HashSet<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                uniqueWords.add(word);
            }
        }

        System.out.println("Уникальные слова:");
        for (String word : uniqueWords) {
            System.out.print(word + " ");
        }
        System.out.println();

        System.out.println("Количество уникальных слов: " + uniqueWords.size());

        Set<String> sortedWords = new TreeSet<>(uniqueWords);
        System.out.println("Уникальные слова в алфавитном порядке:");
        for (String word : sortedWords) {
            System.out.print(word + " ");
        }
        System.out.println();

        Map<String, Integer> freq = countWordFrequency(words);
        System.out.println("Частота слов:");
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }

        scanner.close();
    }

    static String cleanText(String text) {
        StringBuilder result = new StringBuilder();
        String lower = text.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                result.append(c);
            } else {
                result.append(' ');
            }
        }

        return result.toString().trim();
    }

    static Map<String, Integer> countWordFrequency(String[] words) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                freq.put(word, freq.getOrDefault(word, 0) + 1);
            }
        }
        return freq;
    }
}