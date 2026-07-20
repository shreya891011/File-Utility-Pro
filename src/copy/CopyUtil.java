package copy;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyUtil 
{

    public void copyFile(String sourcePath, String destinationPath) 
    {

        try (
                BufferedInputStream input = new BufferedInputStream(new FileInputStream(sourcePath));

                BufferedOutputStream output =  new BufferedOutputStream(new FileOutputStream(destinationPath))
        ) {

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = input.read(buffer)) != -1) 
            {

                output.write(buffer, 0, bytesRead);

            }

            System.out.println("\n======================================");
            System.out.println("File Copied Successfully!");
            System.out.println("Destination : " + destinationPath);
            System.out.println("======================================");

        } 
        catch (IOException e)
        {
            System.out.println("Error : " + e.getMessage());
        }
    }
}