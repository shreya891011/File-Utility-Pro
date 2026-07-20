package manager;

import analyzer.TextAnalyzer;
import copy.CopyUtil;
import encryption.EncryptionUtil;
import fileinfo.FileInfoUtil;
import replace.ReplaceUtil;
import search.SearchUtil;
import utils.FileValidator;

import java.util.Scanner;

public class FileManager
{
    private final Scanner sc = new Scanner(System.in);
    private final EncryptionUtil encryption = new EncryptionUtil();
    private final TextAnalyzer analyzer = new TextAnalyzer();
    private final SearchUtil search = new SearchUtil();
    private final ReplaceUtil replace = new ReplaceUtil();
    private final FileInfoUtil info = new FileInfoUtil();
    private final CopyUtil copy = new CopyUtil();
    private final FileValidator validator = new FileValidator();

    public void start()
    {
        boolean running = true;
        while (running)
        {
            displayMenu();
            int choice;

            try 
            {
                System.out.print("Enter Your Choice : ");
                choice = Integer.parseInt(sc.nextLine());

            } 
            catch (NumberFormatException e)
            {

                System.out.println("\nInvalid input! Please enter a number.");
                continue;

            }

            switch (choice)
            {

                case 1: encryptFile();
                        break;

                case 2:decryptFile();
                       break;

                case 3:analyzeFile();
                       break;
                    
                case 4:searchWord();
                       break;

                case 5:replaceWord();
                       break;

                case 6:showFileInfo();
                       break;

                case 7:copyFile();
                        break;

                case 8: validateFile();
                       break;

                case 9:
                    System.out.println("\n======================================");
                    System.out.println("Thank You For Using File Utility Pro");
                    System.out.println("======================================");
                    running = false;
                    break;

                default: System.out.println("\nInvalid Choice! Please try again.");
            }
        }
        sc.close();
    }

    private void displayMenu()
    {
        System.out.println("\n======================================");
        System.out.println("         FILE UTILITY PRO");
        System.out.println("======================================");
        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");
        System.out.println("3. Analyze File");
        System.out.println("4. Search Word");
        System.out.println("5. Replace Word");
        System.out.println("6. File Information");
        System.out.println("7. Copy File");
        System.out.println("8. Validate File");
        System.out.println("9. Exit");
        System.out.println("======================================");

    }
    private void encryptFile() 
    {
        System.out.print("\nEnter Input File Path : ");
        String inputPath = sc.nextLine();
        if (!validator.validateFile(inputPath))
            return;
        System.out.print("Enter Output File Path : ");
        String outputPath = sc.nextLine();
        encryption.encryptFile(inputPath, outputPath);
    }

    private void decryptFile() 
    {
        System.out.print("\nEnter Encrypted File Path : ");
        String inputPath = sc.nextLine();
        if (!validator.validateFile(inputPath))
            return;
        System.out.print("Enter Output File Path : ");
        String outputPath = sc.nextLine();
        encryption.decryptFile(inputPath, outputPath);
    }
   private void analyzeFile() 
   {
        System.out.print("\nEnter File Path : ");
        String filePath = sc.nextLine();
        if (!validator.validateFile(filePath))
            return;
        analyzer.analyzeFile(filePath);
    }
   private void searchWord() 
   {
        System.out.print("\nEnter File Path : ");
        String filePath = sc.nextLine();
        if (!validator.validateFile(filePath))
            return;
        System.out.print("Enter Word To Search : ");
        String word = sc.nextLine();
        search.searchWord(filePath, word);
    }
   
    private void replaceWord() 
    {
        System.out.print("\nEnter Input File Path : ");
        String inputPath = sc.nextLine();
        if (!validator.validateFile(inputPath))
            return;
        System.out.print("Enter Output File Path : ");
        String outputPath = sc.nextLine();
        System.out.print("Enter Word To Replace : ");
        String oldWord = sc.nextLine();
        System.out.print("Enter New Word : ");
        String newWord = sc.nextLine();
        replace.replaceWord(inputPath, outputPath, oldWord, newWord);
    }

    private void showFileInfo() 
    {
        System.out.print("\nEnter File Path : ");
        String filePath = sc.nextLine();
        if (!validator.validateFile(filePath))
            return;
        info.showFileInfo(filePath);
    }
    
    private void copyFile()
    {
       System.out.print("\nEnter Source File Path : ");
        String sourcePath = sc.nextLine();
        if (!validator.validateFile(sourcePath))
            return;
        System.out.print("Enter Destination File Path : ");
        String destinationPath = sc.nextLine();
        copy.copyFile(sourcePath, destinationPath);
    }

    private void validateFile()
    {
        System.out.print("\nEnter File Path : ");
        String filePath = sc.nextLine();
        validator.validateFile(filePath);
    }

}