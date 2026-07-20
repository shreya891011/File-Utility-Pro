package utils;

import java.io.File;

public class FileValidator
{

    public boolean validateFile(String filePath) 
    {

        File file = new File(filePath);

        System.out.println("\n======================================");
        System.out.println("          FILE VALIDATION");
        System.out.println("======================================");

        if (!file.exists())
        {
            System.out.println("Status       : File does not exist.");
            System.out.println("======================================");
            return false;
        }

        if (!file.isFile()) 
        {
            System.out.println("Status       : Path is not a file.");
            System.out.println("======================================");
            return false;
        }

        System.out.println("File Exists  : Yes");
        System.out.println("Readable     : " + file.canRead());
        System.out.println("Writable     : " + file.canWrite());
        System.out.println("Empty File   : " + (file.length() == 0 ? "Yes" : "No"));

        System.out.println("======================================");

        return true;
    }
}