package Utils;

import java.io.IOException;
import java.util.Properties;

import java.io.FileInputStream;

public class ConfigReader{

private  static Properties prop;
private static FileInputStream fis;
public static String  get(String key) throws IOException {
	 String path = System.getProperty("user.dir")+"\\src\\main\\java\\Configuration\\config.properties";
	  fis = new FileInputStream(path);
	 prop = new Properties();
	 prop.load(fis); 
	 return prop.getProperty(key);
}

}

