package com.textchecker;

import java.io.*;
import java.util.*;

public class FileReaderUtil {
    public static List<String> readWords(String filePath) throws IOException {
        List<String> words = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.replaceAll("[^a-zA-Z ]", "").toLowerCase();
            String[] tokens = line.split("\\s+");
            for (String token : tokens) {
                if (!token.isBlank()) words.add(token);
            }
        }
        reader.close();
        return words;
    }
}
