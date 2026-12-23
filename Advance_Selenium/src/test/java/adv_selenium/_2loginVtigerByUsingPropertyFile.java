package adv_selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class _2loginVtigerByUsingPropertyFile {

	public static void main(String[] args) throws IOException {
		FileInputStream fls = new FileInputStream("./TestData/commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fls);
		
		String BROWSE = pobj.getProperty("browser");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the browse");
		String browser = sc.next();
		
		WebDriver driver = null;
		
		
		if(browser.equals("chrome")) {
			driver = new ChromeDriver();
		}else if(browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}else if(browser.equals("edge")) {
			driver = new EdgeDriver ();
		}else {
			driver = new ChromeDriver();
		}

		  driver.get(URL);
		  
		  driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		  driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		  driver.findElement(By.id("submitButton")).click();
		  driver.findElement(By.linkText("Organizations")).click();
		  
		  driver.quit();

	}

}
