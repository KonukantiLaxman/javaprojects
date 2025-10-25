package com.textchecker;

import java.util.*;

public class TextSimilarity {
    public static double calculateSimilarity(List<String> words1, List<String> words2) {
        Set<String> uniqueWords = new HashSet<>();
        uniqueWords.addAll(words1);
        uniqueWords.addAll(words2);

        Map<String, Integer> freq1 = getFrequency(words1);
        Map<String, Integer> freq2 = getFrequency(words2);

        // Compute cosine similarity
        double dotProduct = 0.0, mag1 = 0.0, mag2 = 0.0;
        for (String word : uniqueWords) {
            int x = freq1.getOrDefault(word, 0);
            int y = freq2.getOrDefault(word, 0);
            dotProduct += x * y;
            mag1 += x * x;
            mag2 += y * y;
        }
        return dotProduct / (Math.sqrt(mag1) * Math.sqrt(mag2)) * 100;
    }

    private static Map<String, Integer> getFrequency(List<String> words) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words)
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        return freq;
    }
}
