package DEMO;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadDataFromCommand { 
@Test
public void readData() {
	WebDriver driver=null;
	String Browser=System.getProperty("browser");
	if(Browser.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
	driver.get(System.getProperty("url"));
}
}
