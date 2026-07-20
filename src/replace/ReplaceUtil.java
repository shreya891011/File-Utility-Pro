package replace;

import java.io.*;

public class ReplaceUtil 
{

    public void replaceWord(String inputPath,String outputPath, String oldWord,String newWord) 
    {

        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputPath));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))
        ) {

            String line;
            while ((line = reader.readLine()) != null) 
            {
                String updatedLine =  line.replaceAll("(?i)\\b" + oldWord + "\\b", newWord);
                writer.write(updatedLine);
                writer.newLine();
            }

            System.out.println("\n====================================");
            System.out.println("Word Replaced Successfully!");
            System.out.println("Updated File : " + outputPath);
            System.out.println("====================================");

        }

        catch(IOException e)
        {
            System.out.println("Error : " + e.getMessage());
        }

    }

}