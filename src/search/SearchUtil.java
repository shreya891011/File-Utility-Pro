package search;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchUtil
{

    public void searchWord(String filePath, String searchWord) 
    {

        int lineNumber = 0;
        int totalOccurrences = 0;
        boolean found = false;

        searchWord = searchWord.toLowerCase();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) 
        {

            String line;

            System.out.println("\n======================================");
            System.out.println("           SEARCH RESULT");
            System.out.println("======================================");

            while ((line = reader.readLine()) != null) 
            {
                lineNumber++;
                String[] words = line.split("\\s+");
                int countInLine = 0;
                for (String word : words) 
                {
                    word = word.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
                    if (word.equals(searchWord)) 
                    {
                        countInLine++;
                        totalOccurrences++;
                        found = true;
                    }
                }
                if (countInLine > 0)
                {
                    System.out.println("Line " + lineNumber + " -> " + countInLine + " occurrence(s)");
                }
            }
            System.out.println("--------------------------------------");

            if (found)
            {
                System.out.println("Word            : " + searchWord);
                System.out.println("Total Occurrences : " + totalOccurrences);

            } 
            else 
            {
                System.out.println("Word '" + searchWord + "' not found.");
            }

            System.out.println("======================================");

        } 
        catch (IOException e) 
        {
            System.out.println("Error : " + e.getMessage());
        }
    }
}