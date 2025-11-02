package helper;

import java.io.File;
import java.util.Date;

public class BaseTestHelper
{
    public static void createSubFolder(String folderPath) {
        File folder = new File(folderPath);
        if (!folder.exists()) {
            boolean created = folder.mkdirs();
            if (!created) {
                System.out.println("Failed to create folder: " + folderPath);
            }
        }
    }


    public static String TimeStamp()
    {
        Date date = new Date();
        String timestamp = date.toString().replace(":","_");
        return timestamp;
    }
}