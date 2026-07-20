package encryption;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class EncryptionUtil
{
    private final int SHIFT = 3;
    public void encryptFile(String inputPath, String outputPath) {

        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputPath));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))
        )
        {
            int ch;
            while ((ch = reader.read()) != -1) 
            {
                writer.write(encryptCharacter((char) ch));
            }
            System.out.println("\n=================================");
            System.out.println("File Encrypted Successfully!");
            System.out.println("Saved To : " + outputPath);
            System.out.println("=================================");

        } 
        catch (IOException e)
        {
           System.out.println("Error : " + e.getMessage());
        }
    }

    public void decryptFile(String inputPath, String outputPath) 
    {
        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputPath));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))
        ) {
            int ch;
            while ((ch = reader.read()) != -1) 
            {
                writer.write(decryptCharacter((char) ch));
            }
            System.out.println("\n=================================");
            System.out.println("File Decrypted Successfully!");
            System.out.println("Saved To : " + outputPath);
            System.out.println("=================================");
        }
        catch (IOException e) 
        {
            System.out.println("Error : " + e.getMessage());
        }
    }
    private char encryptCharacter(char ch) 
    {
        if (Character.isUpperCase(ch))
        {
            return (char) ((ch - 'A' + SHIFT) % 26 + 'A');
        }
        if (Character.isLowerCase(ch))
        {
            return (char) ((ch - 'a' + SHIFT) % 26 + 'a');
        }
        return ch;
    }

    private char decryptCharacter(char ch)
    {
        if (Character.isUpperCase(ch)) 
        {
            return (char) ((ch - 'A' - SHIFT + 26) % 26 + 'A');
        }
        if (Character.isLowerCase(ch)) 
        {
            return (char) ((ch - 'a' - SHIFT + 26) % 26 + 'a');
        }
        return ch;
    }
}