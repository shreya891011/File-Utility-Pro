package analyzer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class TextAnalyzer 
{
    public void analyzeFile(String filePath) 
    {
        int lines = 0;
        int words = 0;
        int characters = 0;
        int paragraphs = 0;
        int emptyLines = 0;

        HashSet<String> uniqueWords = new HashSet<>();
        HashMap<String, Integer> wordFrequency = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath)))
        {
            String line;
            boolean previousLineEmpty = true;
            while ((line = reader.readLine()) != null)
            {
                lines++;
                characters += line.length();

                if (line.trim().isEmpty())
                {
                    emptyLines++;
                    previousLineEmpty = true;
                    continue;
                }

                if (previousLineEmpty) 
                {
                    paragraphs++;
                }

                previousLineEmpty = false;
                String[] wordArray = line.trim().split("\\s+");
                words += wordArray.length;
                for (String word : wordArray) 
                {
                    word = word.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
                    if (!word.isEmpty()) 
                    {
                        uniqueWords.add(word);
                        wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
                    }
                }
            }
            
            String mostFrequentWord = "";
            int maxCount = 0;

            for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) 
            {
                if (entry.getValue() > maxCount) 
                {
                    maxCount = entry.getValue();
                    mostFrequentWord = entry.getKey();
                }
            }

            double avgWords = lines == 0 ? 0 : (double) words / lines;
            System.out.println("\n======================================");
            System.out.println("          TEXT FILE ANALYSIS");
            System.out.println("======================================");
            System.out.println("Total Lines          : " + lines);
            System.out.println("Total Words          : " + words);
            System.out.println("Total Characters     : " + characters);
            System.out.println("Paragraphs           : " + paragraphs);
            System.out.println("Empty Lines          : " + emptyLines);
            System.out.println("Unique Words         : " + uniqueWords.size());
            System.out.println("Most Frequent Word   : " + mostFrequentWord);
            System.out.println("Occurrences          : " + maxCount);
            System.out.printf("Average Words/Line   : %.2f%n", avgWords);
            System.out.println("======================================");

        } 
        catch (IOException e) 
        {
          System.out.println("Error: " + e.getMessage());
        }

    }

}