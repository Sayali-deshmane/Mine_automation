package Library_files;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utilityclass {
    public static String getPFData(String key) throws IOException {
        FileInputStream file=new FileInputStream("C:\\Users\\admin\\IdeaProjects\\Lab_project\\src\\main\\java\\Library_files\\Property.properties");

        Properties p=new Properties();
        p.load(file);

        String value = p.getProperty(key);
        return value;
    }

}
