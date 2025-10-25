package com.textchecker;

import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter path of first file: ");
        String file1 = sc.nextLine();
        System.out.println("Enter path of second file: ");
        String file2 = sc.nextLine();

        try {
            List<String> words1 = FileReaderUtil.readWords(file1);
            List<String> words2 = FileReaderUtil.readWords(file2);

            double similarity = TextSimilarity.calculateSimilarity(words1, words2);
            System.out.printf("Similarity: %.2f%%\n", similarity);
        } catch (IOException e) {
            System.out.println("Error reading files: " + e.getMessage());
        }
    }
}
