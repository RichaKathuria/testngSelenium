package org.utils;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;

public class PropertiesReader {

    static Properties properties;

    public static void readProps(){
        properties=new Properties();
        try(FileReader reader=new FileReader(new File("src//test//resources//config//config.properties"));){
            properties.load(reader);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public static String getValue(String key){
        return properties.getProperty(key);
    }
}
