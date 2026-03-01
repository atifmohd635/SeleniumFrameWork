package Utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesReader {
    public static String raedKey(String key){
        Properties p;
        try {
            String userDir=System.getProperty("user.dir");
            String filePath=userDir+"/src/main/resources/data.properties";
            FileInputStream fileInputStream=new FileInputStream(filePath);
            p=new Properties();
            p.load(fileInputStream);

        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return p.getProperty(key);

    }
}
