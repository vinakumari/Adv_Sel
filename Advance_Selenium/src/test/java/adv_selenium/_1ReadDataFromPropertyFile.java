package adv_selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class _1ReadDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\commondata.properties");
        Properties pobj = new Properties();
        pobj.load(fis); 
         
        System.out.println(pobj.getProperty("browser"));
        System.out.println(pobj.getProperty("url"));
        System.out.println(pobj.getProperty("username"));
        System.out.println(pobj.getProperty("password"));
	}

}
