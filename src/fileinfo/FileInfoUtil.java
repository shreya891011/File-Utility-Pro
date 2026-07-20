package fileinfo;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileInfoUtil 
{

    public void showFileInfo(String filePath) 
    {

        File file = new File(filePath);

        if (!file.exists()) 
        {
            System.out.println("\nFile does not exist!");
            return;
        }

        System.out.println("\n======================================");
        System.out.println("         FILE INFORMATION");
        System.out.println("======================================");

        System.out.println("File Name          : " + file.getName());

        System.out.println("File Path          : " + file.getAbsolutePath());

        if (file.getName().contains("."))
        {

            System.out.println("Extension          : "+ file.getName().substring(file.getName().lastIndexOf('.') + 1));
        } 
        else 
        {
            System.out.println("Extension          : No Extension");
        }

        System.out.println("File Size          : " + file.length() + " bytes");
        System.out.println("Readable           : " + file.canRead());
        System.out.println("Writable           : " + file.canWrite());
        System.out.println("Executable         : " + file.canExecute());
        System.out.println("Hidden             : " + file.isHidden());
        System.out.println("Last Modified      : " + new SimpleDateFormat("dd-MM-yyyy HH:mm:ss") .format(new Date(file.lastModified())));
        System.out.println("======================================");
    }
}