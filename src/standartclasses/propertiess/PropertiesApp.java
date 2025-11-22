package standartclasses.propertiess;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesApp {
    public static void main(String[] args) {
        try{
            Properties properties = new Properties();

            properties.load(new FileInputStream("application.properties"));

            System.out.println(properties.getProperty("name.first"));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
